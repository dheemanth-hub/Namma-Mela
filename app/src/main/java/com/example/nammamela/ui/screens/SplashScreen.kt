package com.example.nammamela.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammamela.ui.theme.*
import kotlinx.coroutines.delay

/**
 * Splash Screen — The curtain rises!
 * Features fade-in animation, app logo, tagline, and auto-navigation after 2 seconds.
 * Inspired by Stitch MCP "Curtain Reveal" transition concept.
 */
@Composable
fun SplashScreen(
    onNavigateToHome: () -> Unit
) {
    // Fade-in animation
    var startAnimation by remember { mutableStateOf(false) }
    val alphaAnim = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 1200, easing = EaseOutCubic),
        label = "splashAlpha"
    )

    // Scale animation for logo
    val scaleAnim = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.6f,
        animationSpec = tween(durationMillis = 1000, easing = EaseOutBack),
        label = "splashScale"
    )

    // Tagline slide-up animation
    val taglineAlpha = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 800, delayMillis = 600, easing = EaseOutCubic),
        label = "taglineAlpha"
    )

    // Auto-navigate after 2 seconds
    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2500)
        onNavigateToHome()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        DarkSurface,
                        DarkPurpleDark,
                        MaroonDark,
                        DarkSurface
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Decorative corner accents
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .align(Alignment.TopCenter)
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(Gold.copy(alpha = 0f), Gold, Gold.copy(alpha = 0f))
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .alpha(alphaAnim.value)
                .padding(32.dp)
        ) {
            // Theater Masks Logo
            Text(
                text = "🎭",
                fontSize = (72 * scaleAnim.value).sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Gold divider
            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(2.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            listOf(Gold.copy(alpha = 0f), Gold, Gold.copy(alpha = 0f))
                        )
                    )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // App Name
            Text(
                text = "NAMMA MELA",
                style = MaterialTheme.typography.displayMedium,
                color = GoldLight,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Subtitle
            Text(
                text = "ನಮ್ಮ ಮೇಳ",
                style = MaterialTheme.typography.headlineSmall,
                color = DeepOrangeLight.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tagline
            Text(
                text = "✨ Preserving Traditional Theater Digitally ✨",
                style = MaterialTheme.typography.bodyLarge,
                color = WarmCream.copy(alpha = taglineAlpha.value * 0.85f),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Light,
                modifier = Modifier.alpha(taglineAlpha.value)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Bottom decorative dots
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.alpha(taglineAlpha.value)
            ) {
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(Gold.copy(alpha = 0.6f), shape = androidx.compose.foundation.shape.CircleShape)
                    )
                }
            }
        }

        // Bottom gold accent
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .align(Alignment.BottomCenter)
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(Gold.copy(alpha = 0f), Gold, Gold.copy(alpha = 0f))
                    )
                )
        )
    }
}
