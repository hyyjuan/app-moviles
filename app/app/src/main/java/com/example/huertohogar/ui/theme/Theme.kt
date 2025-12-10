package com.example.huertohogar.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HuertoColorScheme = lightColorScheme(
    primary = GreenPrimary,
    secondary = GreenDark,
    tertiary = OrangeAccent,
    background = BackgroundLight,
    surface = BackgroundWhite,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextDark,
    onSurface = TextDark,
    error = RedError
)

@Composable
fun HuertoHogarTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HuertoColorScheme,
        typography = HuertoTypography,
        shapes = HuertoShapes,
        content = content
    )
}
