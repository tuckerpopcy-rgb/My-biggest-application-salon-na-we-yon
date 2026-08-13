package com.agon.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.agon.app.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClassesScreen(
    onBack: () -> Unit,
    viewModel: AppViewModel = viewModel()
) {
    val subscriptions by viewModel.subscriptions.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    val userSubscription = subscriptions.find { it.userName == currentUser?.name }
    val isApproved = userSubscription?.status == "approved"
    val isPending = userSubscription?.status == "pending"
    val isRejected = userSubscription?.status == "rejected"

    var showApply by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.School, null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("AI Classes", fontWeight = FontWeight.Bold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Status Banner
            when {
                isApproved -> {
                    item {
                        StatusBanner(
                            icon = Icons.Default.Check,
                            title = "Access Approved!",
                            message = "You have full access to all AI classes. Happy learning!",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                isPending -> {
                    item {
                        StatusBanner(
                            icon = Icons.Default.HourglassEmpty,
                            title = "Application Pending",
                            message = "Please pay 1000 L to Orange Money +23278005188 and wait for Henry Tucker to approve.",
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
                isRejected -> {
                    item {
                        StatusBanner(
                            icon = Icons.Default.Lock,
                            title = "Application Rejected",
                            message = "Your application was not approved. Please contact Henry Tucker.",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                else -> {
                    item {
                        StatusBanner(
                            icon = Icons.Default.School,
                            title = "Apply for Classes",
                            message = "Get full access to Forex, Microsoft Office, and Software Engineering classes for 1000 L.",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Class cards
            item {
                ClassCard(
                    icon = Icons.Default.TrendingUp,
                    title = "Forex Trading",
                    description = "Master currency trading. Learn about pips, leverage, technical analysis, and risk management.",
                    topics = listOf("Currency Pairs", "Pips & Lots", "Technical Analysis", "Risk Management", "Trading Strategies"),
                    isLocked = !isApproved
                )
            }
            item {
                ClassCard(
                    icon = Icons.Default.Description,
                    title = "Microsoft Office",
                    description = "Become an expert in Word, Excel, PowerPoint, and Outlook. Boost your productivity.",
                    topics = listOf("Word Mastery", "Excel Formulas", "PowerPoint Design", "Outlook Tips", "Office 365"),
                    isLocked = !isApproved
                )
            }
            item {
                ClassCard(
                    icon = Icons.Default.Code,
                    title = "Software Engineering",
                    description = "Learn programming from scratch. Python, JavaScript, Kotlin, web development, and more.",
                    topics = listOf("Programming Basics", "Python", "Web Development", "Mobile Apps", "AI/ML"),
                    isLocked = !isApproved
                )
            }

            // Apply button
            if (!isApproved) {
                item {
                    Button(
                        onClick = { showApply = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Icon(Icons.Default.MonetizationOn, null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isPending) "Update Application" else "Apply for 1000 L",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    if (showApply) {
        ApplyForClassesDialog(
            onDismiss = { showApply = false },
            onSubmit = { subjects, phone, transactionId ->
                viewModel.applyForSubscription(subjects, phone, transactionId) { success, message, _ ->
                    if (success) {
                        showApply = false
                    }
                }
            }
        )
    }
}

@Composable
fun StatusBanner(
    icon: ImageVector,
    title: String,
    message: String,
    color: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = Color.White)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun ClassCard(
    icon: ImageVector,
    title: String,
    description: String,
    topics: List<String>,
    isLocked: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isLocked)
                MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.secondary
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = Color.White, modifier = Modifier.size(28.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (isLocked) {
                    Icon(
                        Icons.Default.Lock,
                        contentDescription = "Locked",
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column {
                topics.forEach { topic ->
                    Row(
                        modifier = Modifier.padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isLocked) Icons.Default.Lock else Icons.Default.Check,
                            contentDescription = null,
                            tint = if (isLocked)
                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                            else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = topic,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isLocked)
                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ApplyForClassesDialog(
    onDismiss: () -> Unit,
    onSubmit: (String, String, String) -> Unit
) {
    val subjects = mutableStateListOf("Forex Trading", "Microsoft Office", "Software Engineering")
    var phone by remember { mutableStateOf("") }
    var transactionId by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Apply for Classes") },
        text = {
            Column {
                Text(
                    text = "Subjects:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                subjects.forEach { subject ->
                    Row(
                        modifier = Modifier.padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = true,
                            onCheckedChange = { checked ->
                                if (!checked) subjects.remove(subject)
                            }
                        )
                        Text(subject, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "Payment Details:",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Send 1000 Le to Orange Money:",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = "+23278005188",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Your Phone Number") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = transactionId,
                    onValueChange = { transactionId = it },
                    label = { Text("Orange Money Transaction ID") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (phone.isNotBlank() && transactionId.isNotBlank()) {
                        onSubmit(subjects.joinToString(", "), phone.trim(), transactionId.trim())
                    }
                }
            ) {
                Text("Submit")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
