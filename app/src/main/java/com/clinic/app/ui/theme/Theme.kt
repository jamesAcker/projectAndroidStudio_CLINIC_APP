package com.clinic.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color



private val ClinicColorScheme = lightColorScheme(
    primary = PrimarySoftBlue,
    onPrimary = Color.White,
    primaryContainer = PrimaryLightBlue,
    onPrimaryContainer = PrimaryDarkBlue,
    secondary = SecondaryMint,
    onSecondary = Color.White,
    secondaryContainer = SecondaryLightGreen,
    onSecondaryContainer = SecondaryMint,
    tertiary = InfoBlue,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDEEBFF),
    onTertiaryContainer = InfoBlue,
    background = BackgroundLightGray,
    onBackground = TextDarkGray,
    surface = SurfaceWhite,
    onSurface = TextDarkGray,
    surfaceVariant = SurfaceGray,
    onSurfaceVariant = TextMediumGray,
    error = ErrorRed,
    onError = Color.White,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = ErrorRed
)

@Composable
fun ClinicAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ClinicColorScheme,
        typography = ClinicTypography,
        content = content
    )
}