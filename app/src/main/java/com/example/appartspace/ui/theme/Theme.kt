package com.example.appartspace.ui.theme

import android.app.Activity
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
    primary = PalettePrimary,
    onPrimary = PaletteOffWhite,
    secondary = PaletteOchre,
    onSecondary = PaletteOffWhite,
    tertiary = PaletteBrightOrange,
    background = PaletteNearBlack,
    onBackground = PaletteOffWhite,
    surface = PaletteDeepBrown,
    onSurface = PaletteOffWhite,
    surfaceVariant = PaletteTaupe,
    onSurfaceVariant = PaletteOffWhite
)

private val LightColorScheme = lightColorScheme(
    primary = PalettePrimary,
    onPrimary = PaletteOffWhite,
    secondary = PaletteRust,
    onSecondary = PaletteOffWhite,
    tertiary = PaletteBrightOrange,
    background = PaletteOffWhite,
    onBackground = PaletteNearBlack,
    surface = PaletteSand,
    onSurface = PaletteNearBlack,
    surfaceVariant = PaletteTaupe.copy(alpha = 0.2f),
    onSurfaceVariant = PaletteNearBlack
)

@Composable
fun AppArtSpaceTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is disabled by default to enforce the custom color palette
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
