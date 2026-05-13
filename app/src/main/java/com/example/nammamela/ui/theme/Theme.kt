package com.example.nammamela.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * Namma Mela Theme — "Neo-Heritage" Dark Theme.
 * A dark, theater-inspired color scheme with Gold, Maroon, and Purple accents.
 * Designed to evoke the atmosphere of an evening performance under oil lamps.
 */

// Dark color scheme — Primary theme for the theater experience
private val NammaMelaDarkColorScheme = darkColorScheme(
    primary = GoldLight,
    onPrimary = OnGold,
    primaryContainer = Gold,
    onPrimaryContainer = OnGoldContainer,

    secondary = Color(0xFFFFB4A8),
    onSecondary = Color(0xFF690000),
    secondaryContainer = MaroonContainer,
    onSecondaryContainer = OnMaroonContainer,

    tertiary = Color(0xFFE3C2FF),
    onTertiary = Color(0xFF4A0080),
    tertiaryContainer = PurpleContainer,
    onTertiaryContainer = OnPurpleContainer,

    error = ErrorRed,
    onError = OnError,
    errorContainer = ErrorContainer,
    onErrorContainer = Color(0xFFFFDAD6),

    background = DarkSurface,
    onBackground = CreamDark,
    surface = DarkSurface,
    onSurface = CreamDark,
    surfaceVariant = DarkSurfaceHighest,
    onSurfaceVariant = Color(0xFFD0C5AF),

    outline = Outline,
    outlineVariant = OutlineVariant,
    surfaceTint = SurfaceTint,

    inverseSurface = CreamDark,
    inverseOnSurface = Color(0xFF333025),
    inversePrimary = Color(0xFF735C00)
)

// Light color scheme — Alternative bright theme
private val NammaMelaLightColorScheme = lightColorScheme(
    primary = Gold,
    onPrimary = Color.White,
    primaryContainer = GoldContainer,
    onPrimaryContainer = OnGoldContainer,

    secondary = Maroon,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDAD4),
    onSecondaryContainer = Color(0xFF410000),

    tertiary = DarkPurple,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF0DBFF),
    onTertiaryContainer = DarkPurpleDark,

    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),

    background = WarmCream,
    onBackground = Color(0xFF1E1C12),
    surface = WarmCream,
    onSurface = Color(0xFF1E1C12),
    surfaceVariant = Color(0xFFEDE4CF),
    onSurfaceVariant = Color(0xFF4D4635),

    outline = Color(0xFF7F7667),
    outlineVariant = Color(0xFFD0C5AF),

    inverseSurface = Color(0xFF333025),
    inverseOnSurface = CreamDark,
    inversePrimary = GoldLight
)

/**
 * Main theme composable for Namma Mela app.
 * Uses dark theme by default for the theater atmosphere.
 */
@Composable
fun NammaMelaTheme(
    darkTheme: Boolean = true, // Default to dark for theater ambiance
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        NammaMelaDarkColorScheme
    } else {
        NammaMelaLightColorScheme
    }

    // Set status bar color to match theme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NammaMelaTypography,
        shapes = NammaMelaShapes,
        content = content
    )
}