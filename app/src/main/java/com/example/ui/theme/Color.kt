package com.example.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.material3.MaterialTheme

val PrimaryBlue = Color(0xFF0061A4)
val SecondarySlate = Color(0xFF44474E)
val LightBlueContainer = Color(0xFFD1E4FF)
val OnLightBlueContainer = Color(0xFF001D36)

val BackgroundLight = Color(0xFFFDFBFF)
val SurfaceWhite = Color(0xFFFFFFFF)
val SurfaceVariantCool = Color(0xFFE1E2EC)
val OutlineBorder = Color(0xFFC1C7CE)
val TextDark = Color(0xFF191C20)

// Dark Theme Alternates
val PrimaryBlueDark = Color(0xFF9ECAFF)
val BackgroundDark = Color(0xFF111318)
val SurfaceDark = Color(0xFF191C20)
val TextLight = Color(0xFFE2E2E6)
val OutlineBorderDark = Color(0xFF44474E)

// Yuristimuz Dynamic Custom Colors mapped using Compose Theme
val YuristimuzPrimary: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.primary

val YuristimuzSecondary: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.secondary

val YuristimuzBackground: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.background

val YuristimuzOnBackground: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.onBackground

val YuristimuzOnPrimary: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.onPrimary

val YuristimuzPrimaryContainer: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.primaryContainer

val YuristimuzOnPrimaryContainer: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.onPrimaryContainer

val YuristimuzSecondaryContainer: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.secondaryContainer

val YuristimuzOnSecondaryContainer: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.onSecondary

val YuristimuzBorder: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.outline

val YuristimuzCardBg: Color
    @Composable
    @ReadOnlyComposable
    get() = MaterialTheme.colorScheme.surface

