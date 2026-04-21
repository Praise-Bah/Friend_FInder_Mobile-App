package com.friendradar.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val RadarColorScheme = darkColorScheme(
    primary = RadarGreen,
    onPrimary = DarkBg,
    primaryContainer = RadarGreenDim,
    onPrimaryContainer = TextPrimary,
    secondary = RadarGreenGlow,
    onSecondary = DarkBg,
    background = DarkBg,
    onBackground = TextPrimary,
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = TextMuted,
    error = AccentRed,
    onError = TextPrimary,
)

@Composable
fun FriendRadarTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = RadarColorScheme,
        typography = Typography,
        content = content
    )
}
