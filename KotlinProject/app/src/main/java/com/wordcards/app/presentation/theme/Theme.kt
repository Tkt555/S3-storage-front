package com.wordcards.app.presentation.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = AccentCoral,
    onPrimary = CreamWhite,
    primaryContainer = SoftPink,
    onPrimaryContainer = TextPrimary,
    secondary = MutedPink,
    onSecondary = CreamWhite,
    background = CreamWhite,
    onBackground = TextPrimary,
    surface = SoftBeige,
    onSurface = TextPrimary,
    surfaceVariant = WarmBeige,
    onSurfaceVariant = TextSecondary,
    outline = MutedPink
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPink,
    onPrimary = DarkBackground,
    primaryContainer = DarkCard,
    onPrimaryContainer = TextOnDark,
    secondary = MutedPink,
    onSecondary = DarkBackground,
    background = DarkBackground,
    onBackground = TextOnDark,
    surface = DarkSurface,
    onSurface = TextOnDark,
    surfaceVariant = DarkCard,
    onSurfaceVariant = SoftBeige,
    outline = DarkBeige
)

@Composable
fun WordCardsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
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
        typography = WordCardsTypography,
        content = content
    )
}
