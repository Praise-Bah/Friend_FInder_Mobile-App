package com.friendradar.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = FriendRadarGreen,
    background = FriendRadarDark,
    surface = FriendRadarDark,
)

private val LightColorScheme = lightColorScheme(
    primary = FriendRadarGreen,
    background = FriendRadarLight,
    surface = FriendRadarLight,
)

@Composable
fun FriendRadarTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
