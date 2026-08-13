package com.agon.app.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.style.TextAlign
import com.agon.app.ui.theme.PremiumTheme

/**
 * A hidden developer access symbol. Long press or tap multiple times to trigger developer panel.
 * The symbol is "∞" (infinity) which is subtle and discreet.
 */
@Composable
fun HiddenDeveloperAccess(
    onAccess: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var tapCount by remember { mutableStateOf(0) }

    val transition = rememberInfiniteTransition(label = "glow")
    val alpha by transition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Box(
        modifier = modifier
            .size(28.dp)
            .clip(CircleShape)
            .background(Color.Transparent)
            .clickable {
                tapCount++
                if (tapCount >= 5) {
                    onAccess()
                    tapCount = 0
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "∞",
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.25f * alpha),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * Animated shimmering gradient background for premium feel.
 */
@Composable
fun PremiumGradientBackground(
    premiumTheme: PremiumTheme,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val transition = rememberInfiniteTransition(label = "gradient")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 15000, easing = LinearEasing)
        ),
        label = "rotation"
    )

    val colors = when (premiumTheme) {
        PremiumTheme.ROYAL_PURPLE -> listOf(Color(0xFF6A1B9A), Color(0xFFCE93D8), Color(0xFF4A148C))
        PremiumTheme.SUNSET -> listOf(Color(0xFFFF6B35), Color(0xFFFFD54F), Color(0xFFFF8A65))
        PremiumTheme.OCEAN -> listOf(Color(0xFF008B8B), Color(0xFF4DD0E1), Color(0xFF00ACC1))
        PremiumTheme.MIDNIGHT -> listOf(Color(0xFF191970), Color(0xFFB0C4DE), Color(0xFFE8B4B8))
        PremiumTheme.TROPICAL -> listOf(Color(0xFF2E7D32), Color(0xFFD84315), Color(0xFF1565C0))
        PremiumTheme.DEFAULT -> listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.tertiary
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = colors,
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(1000f, 1000f)
                )
            )
    ) {
        content()
    }
}

/**
 * A glowing button for premium actions.
 */
@Composable
fun GlowButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val transition = rememberInfiniteTransition(label = "glow")
    val glowAlpha by transition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow-alpha"
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = glowAlpha),
                        MaterialTheme.colorScheme.secondary.copy(alpha = glowAlpha)
                    )
                )
            )
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

/**
 * Animated sparkle icon for premium content.
 */
@Composable
fun SparkleIcon(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary
) {
    val transition = rememberInfiniteTransition(label = "sparkle")
    val scale by transition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )
    Icon(
        imageVector = Icons.Default.AutoAwesome,
        contentDescription = "Premium",
        modifier = modifier.scale(scale),
        tint = color
    )
}

/**
 * Decorative starfield/particles for premium themes.
 */
@Composable
fun StarfieldBackground(
    modifier: Modifier = Modifier,
    primaryColor: Color = MaterialTheme.colorScheme.primary,
    secondaryColor: Color = MaterialTheme.colorScheme.secondary
) {
    val transition = rememberInfiniteTransition(label = "stars")
    val float by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing)
        ),
        label = "float"
    )

    Box(modifier = modifier.fillMaxSize()) {
        // Multiple stars/particles at different positions
        listOf(
            Triple(0.1f, 0.2f, 6),
            Triple(0.8f, 0.1f, 4),
            Triple(0.3f, 0.7f, 8),
            Triple(0.9f, 0.5f, 5),
            Triple(0.5f, 0.3f, 7),
            Triple(0.7f, 0.8f, 3),
            Triple(0.2f, 0.9f, 6),
            Triple(0.6f, 0.4f, 4),
            Triple(0.4f, 0.6f, 5),
            Triple(0.85f, 0.75f, 3)
        ).forEach { (x, y, size) ->
            val offsetY = (float * 20).toInt()
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentSize(Alignment.TopStart)
                    .padding(start = (x * 350).dp, top = (y * 700).dp - offsetY.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(size.dp)
                        .clip(CircleShape)
                        .background(
                            if (listOf(0, 2, 4, 6, 8).contains((x * 100).toInt() % 10))
                                primaryColor.copy(alpha = 0.6f)
                            else secondaryColor.copy(alpha = 0.6f)
                        )
                )
            }
        }
    }
}

/**
 * Premium card with gradient border and glow effect.
 */
@Composable
fun PremiumCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val transition = rememberInfiniteTransition(label = "premium")
    val glowAlpha by transition.animateFloat(
        initialValue = 0.2f,
        targetValue = 0.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

    Card(
        modifier = modifier
            .border(
                BorderStroke(
                    1.5.dp,
                    Brush.linearGradient(
                        listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = glowAlpha),
                            MaterialTheme.colorScheme.secondary.copy(alpha = glowAlpha),
                            MaterialTheme.colorScheme.tertiary.copy(alpha = glowAlpha)
                        )
                    )
                ),
                RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = { onClick?.invoke() }
    ) {
        content()
    }
}
