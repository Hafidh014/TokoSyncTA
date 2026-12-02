package com.example.tokosync.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(primary = TealPrimaryDark, secondary = TealSecondaryDark)
private val LightColorScheme = lightColorScheme(primary = TealPrimary, secondary = TealSecondary)

@Composable
fun TokoSyncTheme(darkTheme: Boolean = isSystemInDarkTheme(), dynamicColor: Boolean = false, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme, typography = Typography, content = content)
}
