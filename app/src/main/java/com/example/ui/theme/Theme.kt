package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class AppThemePreset(val label: String, val bgTop: Color, val bgBottom: Color, val cardAccent: Color, val borderGlow: Color) {
    COSMIC_PURPLE(
        label = "Cosmic Purple",
        bgTop = Color(0xFF1B1454),
        bgBottom = Color(0xFF0E0B2B),
        cardAccent = Color(0xFF5D27B0),
        borderGlow = Color(0xFF7B4DFF)
    ),
    MIDNIGHT_OCEAN(
        label = "Midnight Ocean",
        bgTop = Color(0xFF0B2545),
        bgBottom = Color(0xFF061529),
        cardAccent = Color(0xFF134E8E),
        borderGlow = Color(0xFF22D3EE)
    ),
    EMERALD_VAULT(
        label = "Emerald Vault",
        bgTop = Color(0xFF10312B),
        bgBottom = Color(0xFF081B18),
        cardAccent = Color(0xFF146356),
        borderGlow = Color(0xFF22E55D)
    )
}

@Immutable
data class IponExtendedColors(
    val bgTop: Color = AppThemePreset.COSMIC_PURPLE.bgTop,
    val bgBottom: Color = AppThemePreset.COSMIC_PURPLE.bgBottom,
    val cardAccent: Color = AppThemePreset.COSMIC_PURPLE.cardAccent,
    val borderGlow: Color = AppThemePreset.COSMIC_PURPLE.borderGlow,
    val gold: Color = GoldPrimary,
    val goldDeep: Color = GoldDeep,
    val emerald: Color = EmeraldGreen,
    val cyan: Color = CyanBright,
    val pink: Color = HotPink,
    val flame: Color = FlameOrange
)

val LocalIponColors = staticCompositionLocalOf { IponExtendedColors() }

private val IponShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun IponGoalsTheme(
    themePreset: AppThemePreset = AppThemePreset.COSMIC_PURPLE,
    content: @Composable () -> Unit
) {
    val extended = IponExtendedColors(
        bgTop = themePreset.bgTop,
        bgBottom = themePreset.bgBottom,
        cardAccent = themePreset.cardAccent,
        borderGlow = themePreset.borderGlow
    )

    val colorScheme = darkColorScheme(
        primary = GoldPrimary,
        onPrimary = Color(0xFF2A1800),
        primaryContainer = themePreset.cardAccent,
        onPrimaryContainer = TextWhite,
        secondary = CyanBright,
        onSecondary = Color(0xFF00212E),
        secondaryContainer = CardNavyLight,
        onSecondaryContainer = TextWhite,
        tertiary = HotPink,
        onTertiary = TextWhite,
        background = themePreset.bgBottom,
        onBackground = TextWhite,
        surface = CardNavy,
        onSurface = TextWhite,
        surfaceVariant = CardNavyLight,
        onSurfaceVariant = TextLavender,
        outline = themePreset.borderGlow,
        error = CoralAlert,
        onError = TextWhite
    )

    CompositionLocalProvider(LocalIponColors provides extended) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = IponTypography,
            shapes = IponShapes,
            content = content
        )
    }
}
