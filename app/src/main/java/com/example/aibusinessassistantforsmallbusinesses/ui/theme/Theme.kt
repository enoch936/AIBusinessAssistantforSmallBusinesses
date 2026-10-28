package com.example.aibusinessassistantforsmallbusinesses.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ParchxaPrimaryDark,
    secondary = ParchxaSecondaryDark,
    tertiary = ParchxaTertiaryDark,
    background = ParchxaBackgroundDark,
    surface = ParchxaSurfaceDark,
    surfaceVariant = ParchxaSurfaceVariantDark,
    onSurface = ParchxaOnSurfaceDark
)

private val LightColorScheme = lightColorScheme(
    primary = ParchxaPrimary,
    onPrimary = ParchxaOnPrimary,
    secondary = ParchxaSecondary,
    tertiary = ParchxaTertiary,
    background = ParchxaBackgroundLight,
    surface = ParchxaSurfaceLight,
    surfaceVariant = ParchxaSurfaceVariantLight,
    onSurface = ParchxaOnSurfaceLight,
    onSurfaceVariant = ParchxaOnSurfaceVariantLight
)

@Composable
fun ParchxaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
fun AIBusinessAssistantForSmallBusinessesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    ParchxaTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}
