package com.treinetic.dealzone.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = ShopPrimary,
    onPrimary = Color.White,
    primaryContainer = ShopPrimaryLight,
    onPrimaryContainer = ShopPrimary,
    background = ShopBackground,
    onBackground = TextDark,
    surface = Color.White,
    onSurface = TextDark,
    onSurfaceVariant = TextGray,
    outlineVariant = DividerGray,
    error = ShopRed
)

@Composable
fun DealZoneTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content
    )
}
