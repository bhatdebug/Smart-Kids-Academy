package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightAcademyColorScheme = lightColorScheme(
    primary = AcademyBlue,
    onPrimary = CardWhite,
    primaryContainer = AcademyBlueSoft,
    onPrimaryContainer = AcademyBlueDark,
    secondary = CoralOrange,
    onSecondary = CardWhite,
    secondaryContainer = CoralOrangeSoft,
    onSecondaryContainer = CoralOrangeDark,
    tertiary = MeadowGreen,
    onTertiary = CardWhite,
    tertiaryContainer = MeadowGreenSoft,
    onTertiaryContainer = MeadowGreenDark,
    background = CreamBackground,
    onBackground = InkDark,
    surface = CardWhite,
    onSurface = InkDark,
    surfaceVariant = SurfaceWarm,
    onSurfaceVariant = InkMuted,
    outline = SurfaceOutline,
    outlineVariant = SurfaceOutline,
    error = CrimsonError,
    onError = CardWhite,
    errorContainer = CrimsonSoft,
    onErrorContainer = CrimsonError
)

private val DarkAcademyColorScheme = darkColorScheme(
    primary = ColorTokens.DarkPrimary,
    onPrimary = NightBackground,
    primaryContainer = AcademyBlueDark,
    onPrimaryContainer = AcademyBlueSoft,
    secondary = ColorTokens.DarkSecondary,
    onSecondary = NightBackground,
    secondaryContainer = CoralOrangeDark,
    onSecondaryContainer = CoralOrangeSoft,
    tertiary = ColorTokens.DarkTertiary,
    onTertiary = NightBackground,
    tertiaryContainer = MeadowGreenDark,
    onTertiaryContainer = MeadowGreenSoft,
    background = NightBackground,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightInkMuted,
    outline = NightOutline,
    outlineVariant = NightOutline,
    error = ColorTokens.DarkError,
    onError = NightBackground
)

private object ColorTokens {
    val DarkPrimary = androidx.compose.ui.graphics.Color(0xFF8BB8FF)
    val DarkSecondary = androidx.compose.ui.graphics.Color(0xFFFFAB8C)
    val DarkTertiary = androidx.compose.ui.graphics.Color(0xFF7BE09C)
    val DarkError = androidx.compose.ui.graphics.Color(0xFFFF9B9B)
}

val AcademyShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun SmartKidsAcademyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkAcademyColorScheme else LightAcademyColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AcademyTypography,
        shapes = AcademyShapes,
        content = content
    )
}
