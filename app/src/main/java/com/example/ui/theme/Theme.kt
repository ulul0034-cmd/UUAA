package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SportGlassColorScheme = darkColorScheme(
    primary = ElectricPulseBlue,
    onPrimary = SoftCreamText,
    primaryContainer = DeepCobaltPressed,
    onPrimaryContainer = SoftCreamText,
    secondary = VitalityAmber,
    onSecondary = ObsidianCanvas,
    secondaryContainer = VitalityAmberSoft,
    onSecondaryContainer = SoftCreamText,
    tertiary = Sdg3Emerald,
    onTertiary = SoftCreamText,
    background = ObsidianCanvas,
    onBackground = SoftCreamText,
    surface = DeepSlateSurface,
    onSurface = SoftCreamText,
    surfaceVariant = GlassCardSurface,
    onSurfaceVariant = MutedSlateText,
    outline = GlassHighlightBorder,
    error = ErrorCoral,
    onError = SoftCreamText
)

private val RekreAktifShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(34.dp)
)

@Composable
fun RekreAktifTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SportGlassColorScheme,
        typography = RekreAktifTypography,
        shapes = RekreAktifShapes,
        content = content
    )
}
