package com.latihan.mobilelanjut.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = IndigoSecondary,
    secondary = IndigoPrimary,
    surface = IndigoOnSurface,
    background = IndigoOnSurface,
    onPrimary = IndigoOnPrimary,
    onSurface = IndigoSurfaceSoft
)

private val LightColorScheme = lightColorScheme(
    primary = IndigoPrimary,
    secondary = IndigoSecondary,
    surface = IndigoSurfaceSoft,
    background = IndigoBackground,
    onPrimary = IndigoOnPrimary,
    onSurface = IndigoOnSurface,
    surfaceContainer = IndigoSurfaceSoft
)

@Composable
fun LatihanP3_ChafidzShafrijalTheme(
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
