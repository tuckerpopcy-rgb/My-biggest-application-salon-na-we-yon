package com.agon.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.agon.app.ui.screens.AboutScreen
import com.agon.app.ui.screens.AIScreen
import com.agon.app.ui.screens.AuthScreen
import com.agon.app.ui.screens.ClassesScreen
import com.agon.app.ui.screens.DeveloperPanelScreen
import com.agon.app.ui.screens.HomeScreen
import com.agon.app.ui.screens.MarketScreen
import com.agon.app.ui.screens.NewsScreen
import com.agon.app.ui.screens.NotificationsScreen
import com.agon.app.ui.screens.PremiumThemesScreen
import com.agon.app.ui.screens.ProfileScreen
import com.agon.app.ui.screens.QuizScreen
import com.agon.app.ui.screens.SettingsScreen
import com.agon.app.ui.screens.SplashScreen
import com.agon.app.ui.screens.VideoChatScreen
import com.agon.app.ui.screens.VoiceChatScreen
import com.agon.app.ui.screens.WelcomeTutorialScreen
import com.agon.app.ui.theme.AgonAppTheme
import com.agon.app.ui.theme.PremiumTheme as ThemeEnum
import com.agon.app.viewmodel.AppViewModel
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            AppRoot()
        }
    }
}

@Composable
fun AppRoot() {
    val vm: AppViewModel = viewModel()
    val tutorialShown by vm.tutorialShown.collectAsState()
    val loggedInUserId by vm.loggedInUserId.collectAsState()
    val currentUser by vm.currentUser.collectAsState()
    val themeName by vm.premiumTheme.collectAsState()
    val darkMode by vm.darkMode.collectAsState()

    val systemDark = isSystemInDarkTheme()
    val isDark = when (darkMode) {
        "dark" -> true
        "light" -> false
        else -> systemDark
    }

    val themeType: ThemeEnum = when (themeName) {
        "ROYAL_PURPLE" -> ThemeEnum.ROYAL_PURPLE
        "SUNSET" -> ThemeEnum.SUNSET
        "OCEAN" -> ThemeEnum.OCEAN
        "MIDNIGHT" -> ThemeEnum.MIDNIGHT
        "TROPICAL" -> ThemeEnum.TROPICAL
        else -> ThemeEnum.DEFAULT
    }

    AgonAppTheme(darkTheme = isDark, premiumTheme = themeType) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = androidx.compose.material3.MaterialTheme.colorScheme.background
        ) {
            var showSplash by remember { mutableStateOf(true) }

            LaunchedEffect(Unit) {
                delay(1500)
                showSplash = false
            }

            if (showSplash) {
                SplashScreen()
            } else {
                MainApp(
                    showTutorial = !tutorialShown && loggedInUserId == 0L,
                    isLoggedIn = loggedInUserId > 0L && currentUser != null,
                    onLogout = { vm.logout() },
                    onMarkTutorialShown = { vm.markTutorialShown() },
                    viewModel = vm
                )
            }
        }
    }
}

@Composable
fun MainApp(
    showTutorial: Boolean,
    isLoggedIn: Boolean,
    onLogout: () -> Unit,
    onMarkTutorialShown: () -> Unit,
    viewModel: AppViewModel
) {
    var currentScreen by remember { mutableStateOf("home") }

    when {
        showTutorial -> {
            WelcomeTutorialScreen(
                onComplete = onMarkTutorialShown,
                onDeveloperAccess = { currentScreen = "developer_panel" }
            )
            if (currentScreen == "developer_panel") {
                DeveloperPanelScreen(
                    onBack = { currentScreen = "home" },
                    viewModel = viewModel
                )
            }
        }
        !isLoggedIn -> {
            AuthScreen(
                onLogin = { email, password ->
                    viewModel.login(email, password) { _, _ -> }
                },
                onRegister = { name, email, phone, password, tribe, language ->
                    viewModel.registerUser(name, email, phone, password, tribe, language) { _, _ -> }
                },
                onDeveloperLogin = {
                    viewModel.loginAsDeveloper { _, _ -> }
                },
                onDeveloperAccess = { currentScreen = "developer_panel" }
            )
            if (currentScreen == "developer_panel") {
                DeveloperPanelScreen(
                    onBack = { currentScreen = "home" },
                    viewModel = viewModel
                )
            }
        }
        else -> {
            MainAppContent(
                currentScreen = currentScreen,
                onNavigate = { currentScreen = it },
                onLogout = onLogout,
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun MainAppContent(
    currentScreen: String,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    viewModel: AppViewModel
) {
    val navController = rememberNavController()

    LaunchedEffect(currentScreen) {
        if (currentScreen != "home") {
            navController.navigate(currentScreen)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (currentScreen == "home" || currentScreen == "settings" || currentScreen == "market" || currentScreen == "profile") {
                BottomNav(
                    currentScreen = currentScreen,
                    onNavigate = onNavigate
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(
                    onNavigate = { onNavigate(it) },
                    onLogout = onLogout,
                    viewModel = viewModel
                )
            }
            composable("settings") {
                SettingsScreen(
                    onBack = { onNavigate("home") },
                    onAbout = { onNavigate("about") },
                    onThemes = { onNavigate("premium_themes") },
                    onProfile = { onNavigate("profile") },
                    onLogout = onLogout,
                    viewModel = viewModel
                )
            }
            composable("market") {
                MarketScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("news") {
                NewsScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("ai") {
                AIScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("quiz") {
                QuizScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("classes") {
                ClassesScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("voice") {
                VoiceChatScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("video") {
                VideoChatScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("notifications") {
                NotificationsScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("profile") {
                ProfileScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
            composable("about") {
                AboutScreen(onBack = { onNavigate("settings") }, viewModel = viewModel)
            }
            composable("premium_themes") {
                PremiumThemesScreen(onBack = { onNavigate("settings") }, viewModel = viewModel)
            }
            composable("developer_panel") {
                DeveloperPanelScreen(onBack = { onNavigate("home") }, viewModel = viewModel)
            }
        }
    }
}

@Composable
fun BottomNav(
    currentScreen: String,
    onNavigate: (String) -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = currentScreen == "home",
            onClick = { onNavigate("home") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Storefront, contentDescription = "Market") },
            label = { Text("Market") },
            selected = currentScreen == "market",
            onClick = { onNavigate("market") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            label = { Text("Profile") },
            selected = currentScreen == "profile",
            onClick = { onNavigate("profile") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
            label = { Text("Settings") },
            selected = currentScreen == "settings",
            onClick = { onNavigate("settings") }
        )
    }
}
