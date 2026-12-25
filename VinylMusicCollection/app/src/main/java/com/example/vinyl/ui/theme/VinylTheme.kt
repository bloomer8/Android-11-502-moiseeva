package com.example.vinyl.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

@Composable
fun VinylTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Orange,
            background = Paper,
            surface = Paper,
            onSurface = Ink
        ),
        typography = Typography(),
        content = content
    )
}
