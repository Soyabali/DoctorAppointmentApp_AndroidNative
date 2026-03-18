package com.example.hrms.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// ── Light Color Scheme ───────────────────────────────────────────────────────
private val LightColorScheme = lightColorScheme(
    primary          = Primary,
    onPrimary        = TextOnPrimary,
    background       = BackgroundLight,
    onBackground     = TextPrimary,
    surface          = SurfaceLight,
    onSurface        = TextPrimary,
    secondaryContainer = Primary.copy(alpha = 0.12f),
)

// ── Dark Color Scheme ────────────────────────────────────────────────────────
private val DarkColorScheme = darkColorScheme(
    primary          = PrimaryDark,
    onPrimary        = TextOnPrimary,
    background       = BackgroundDark,
    onBackground     = SurfaceLight,
    surface          = SurfaceDark,
    onSurface        = SurfaceLight,
    secondaryContainer = PrimaryDark.copy(alpha = 0.20f),
)

// ── App Theme ────────────────────────────────────────────────────────────────
/**
 * HrmsTheme wraps the entire app with Material 3 theming.
 * It automatically switches between light and dark based on the system setting.
 */
@Composable
fun HrmsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}