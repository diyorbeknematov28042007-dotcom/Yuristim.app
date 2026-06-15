package com.example.ui.theme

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
    primary = PrimaryBlueDark,
    secondary = SecondarySlate,
    tertiary = LightBlueContainer,
    background = BackgroundDark,
    surface = SurfaceDark,
    surfaceVariant = OutlineBorderDark,
    onPrimary = BackgroundDark,
    onSecondary = TextLight,
    onTertiary = OnLightBlueContainer,
    onBackground = TextLight,
    onSurface = TextLight,
    outline = OutlineBorderDark
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    secondary = SecondarySlate,
    tertiary = LightBlueContainer,
    background = BackgroundLight,
    surface = SurfaceWhite,
    surfaceVariant = SurfaceVariantCool,
    onPrimary = SurfaceWhite,
    onSecondary = SurfaceWhite,
    onTertiary = OnLightBlueContainer,
    onBackground = TextDark,
    onSurface = TextDark,
    outline = OutlineBorder
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set false to ensure Yuristimuz's gorgeous thematic styling is perfectly preserved
    content: @Composable () -> Unit,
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
