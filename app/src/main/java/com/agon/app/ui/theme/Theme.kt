package com.agon.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Primary80,
    secondary = Secondary80,
    tertiary = Tertiary80,
    background = Background80,
    surface = Surface80,
    onPrimary = OnPrimary80,
    onSurface = OnSurface80,
    onBackground = OnSurface80,
)

private val LightColorScheme = lightColorScheme(
    primary = Primary40,
    secondary = Secondary40,
    tertiary = Tertiary40,
    background = Background40,
    surface = Surface40,
    onPrimary = OnPrimary40,
    onSurface = OnSurface40,
    onBackground = OnSurface40,
)

// Premium theme: Royal Purple
private val RoyalPurpleDark = darkColorScheme(
    primary = Color(0xFFCE93D8),
    secondary = Color(0xFFF48FB1),
    tertiary = Color(0xFFFFD54F),
    background = Color(0xFF1A0A2E),
    surface = Color(0xFF2A1A3E),
    onPrimary = Color(0xFF000000),
    onSurface = Color(0xFFE8D5F2),
    onBackground = Color(0xFFE8D5F2),
)

private val RoyalPurpleLight = lightColorScheme(
    primary = Color(0xFF6A1B9A),
    secondary = Color(0xFFC2185B),
    tertiary = Color(0xFFFFD700),
    background = Color(0xFFF3E5F5),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color(0xFFFFFFFF),
    onSurface = Color(0xFF2A1A3E),
    onBackground = Color(0xFF2A1A3E),
)

// Premium theme: Sunset Orange
private val SunsetDark = darkColorScheme(
    primary = Color(0xFFFFAB91),
    secondary = Color(0xFFFFD54F),
    tertiary = Color(0xFFCE93D8),
    background = Color(0xFF1A0F0A),
    surface = Color(0xFF2A1A10),
    onPrimary = Color(0xFF000000),
    onSurface = Color(0xFFFFE5D9),
    onBackground = Color(0xFFFFE5D9),
)

private val SunsetLight = lightColorScheme(
    primary = Color(0xFFFF6B35),
    secondary = Color(0xFFFFA726),
    tertiary = Color(0xFFAB47BC),
    background = Color(0xFFFFF8F0),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A0F0A),
    onBackground = Color(0xFF1A0F0A),
)

// Premium theme: Ocean Teal
private val OceanDark = darkColorScheme(
    primary = Color(0xFF4DD0E1),
    secondary = Color(0xFF81D4FA),
    tertiary = Color(0xFFFFD54F),
    background = Color(0xFF0A1A1F),
    surface = Color(0xFF1A2A2F),
    onPrimary = Color(0xFF000000),
    onSurface = Color(0xFFD5F1F5),
    onBackground = Color(0xFFD5F1F5),
)

private val OceanLight = lightColorScheme(
    primary = Color(0xFF008B8B),
    secondary = Color(0xFF00ACC1),
    tertiary = Color(0xFFFF8F00),
    background = Color(0xFFF0FAFA),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0A1A1F),
    onBackground = Color(0xFF0A1A1F),
)

// Premium theme: Midnight Rose
private val MidnightDark = darkColorScheme(
    primary = Color(0xFFE8B4B8),
    secondary = Color(0xFFBCA07A),
    tertiary = Color(0xFFCE93D8),
    background = Color(0xFF0A0A1A),
    surface = Color(0xFF1A1A2E),
    onPrimary = Color(0xFF000000),
    onSurface = Color(0xFFF5E8EA),
    onBackground = Color(0xFFF5E8EA),
)

private val MidnightLight = lightColorScheme(
    primary = Color(0xFF191970),
    secondary = Color(0xFFB0C4DE),
    tertiary = Color(0xFFD2691E),
    background = Color(0xFFF0F0F8),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0A0A1A),
    onBackground = Color(0xFF0A0A1A),
)

// Premium theme: Tropical Pearl
private val TropicalDark = darkColorScheme(
    primary = Color(0xFFFFD54F),
    secondary = Color(0xFFFF8A65),
    tertiary = Color(0xFFA5D6A7),
    background = Color(0xFF1A2A1A),
    surface = Color(0xFF2A3A2A),
    onPrimary = Color(0xFF000000),
    onSurface = Color(0xFFF5F5DC),
    onBackground = Color(0xFFF5F5DC),
)

private val TropicalLight = lightColorScheme(
    primary = Color(0xFF2E7D32),
    secondary = Color(0xFFD84315),
    tertiary = Color(0xFF1565C0),
    background = Color(0xFFF1F8E9),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A2A1A),
    onBackground = Color(0xFF1A2A1A),
)

enum class PremiumTheme {
    DEFAULT, ROYAL_PURPLE, SUNSET, OCEAN, MIDNIGHT, TROPICAL
}

@Composable
fun AgonAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    premiumTheme: PremiumTheme = PremiumTheme.DEFAULT,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        premiumTheme == PremiumTheme.ROYAL_PURPLE -> if (darkTheme) RoyalPurpleDark else RoyalPurpleLight
        premiumTheme == PremiumTheme.SUNSET -> if (darkTheme) SunsetDark else SunsetLight
        premiumTheme == PremiumTheme.OCEAN -> if (darkTheme) OceanDark else OceanLight
        premiumTheme == PremiumTheme.MIDNIGHT -> if (darkTheme) MidnightDark else MidnightLight
        premiumTheme == PremiumTheme.TROPICAL -> if (darkTheme) TropicalDark else TropicalLight
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content,
    )
}
