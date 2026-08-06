package com.aha.healthassistant.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = White,
    secondary = SecondaryTeal,
    onSecondary = White,
    tertiary = AccentYellow,
    background = LightBackground,
    onBackground = DarkText,
    surface = White,
    onSurface = DarkText,
    error = EmergencyRed,
    onError = White
)

@Composable
fun AHAHealthAssistantTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}
