package com.shunmugawalls.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = InkColor,
    onPrimary = BgColor,
    secondary = AccentColor,
    onSecondary = InkColor,
    background = BgColor,
    onBackground = InkColor,
    surface = BgColor,
    onSurface = InkColor
)

@Composable
fun ShunmugaWallsTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
