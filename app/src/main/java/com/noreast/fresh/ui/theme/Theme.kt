package com.noreast.fresh.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = XQLIPrimary,
    secondary = XQLIAccent,
    background = XQLIBackground,
    surface = XQLISurface,
    onPrimary = XQLIOnPrimary,
    onBackground = XQLIOnSurface,
    onSurface = XQLIOnSurface,
    onSurfaceVariant = XQLIMuted,
    outline = XQLIBorder,
    error = Color(0xFFE74C3C),
)

@Composable
fun ProductAppXQLITheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
