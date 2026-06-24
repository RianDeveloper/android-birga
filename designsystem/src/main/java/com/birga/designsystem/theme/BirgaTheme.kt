package com.birga.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class BirgaExtendedColors(
    val success: Color,
    val danger: Color,
    val divider: Color,
    val onSurfaceVariant: Color,
)

val LocalBirgaExtendedColors = staticCompositionLocalOf {
    BirgaExtendedColors(
        success = BirgaColors.Success,
        danger = BirgaColors.Danger,
        divider = BirgaColors.Divider,
        onSurfaceVariant = BirgaColors.OnSurfaceVariant,
    )
}

private val LightColorScheme = lightColorScheme(
    primary = BirgaColors.Primary,
    onPrimary = BirgaColors.OnPrimary,
    secondary = BirgaColors.Secondary,
    background = BirgaColors.Background,
    onBackground = BirgaColors.OnBackground,
    surface = BirgaColors.Surface,
    onSurface = BirgaColors.OnSurface,
    surfaceVariant = BirgaColors.SurfaceVariant,
)

private val DarkColorScheme = darkColorScheme(
    primary = BirgaColors.PrimaryDark,
    onPrimary = BirgaColors.OnPrimary,
    secondary = BirgaColors.Secondary,
    background = BirgaColors.BackgroundDark,
    onBackground = BirgaColors.OnBackgroundDark,
    surface = BirgaColors.SurfaceDark,
    onSurface = BirgaColors.OnSurfaceDark,
    surfaceVariant = BirgaColors.SurfaceVariantDark,
)

@Composable
fun BirgaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) {
        BirgaExtendedColors(
            success = BirgaColors.Success,
            danger = BirgaColors.Danger,
            divider = BirgaColors.DividerDark,
            onSurfaceVariant = BirgaColors.OnSurfaceVariantDark,
        )
    } else {
        BirgaExtendedColors(
            success = BirgaColors.Success,
            danger = BirgaColors.Danger,
            divider = BirgaColors.Divider,
            onSurfaceVariant = BirgaColors.OnSurfaceVariant,
        )
    }

    CompositionLocalProvider(LocalBirgaExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = BirgaTypography,
            content = content,
        )
    }
}

object BirgaThemeTokens {
    val extendedColors: BirgaExtendedColors
        @Composable get() = LocalBirgaExtendedColors.current

    val success: Color
        @Composable get() = extendedColors.success

    val danger: Color
        @Composable get() = extendedColors.danger

    val divider: Color
        @Composable get() = extendedColors.divider

    val onSurfaceVariant: Color
        @Composable get() = extendedColors.onSurfaceVariant
}
