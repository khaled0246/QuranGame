package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = NeonEmerald,
    onPrimary = NeonEmeraldDark,
    primaryContainer = NeonEmeraldContainer,
    onPrimaryContainer = Color(0xFFB5FFEA),
    secondary = RadiantGold,
    onSecondary = RadiantGoldDark,
    secondaryContainer = RadiantGoldContainer,
    onSecondaryContainer = Color(0xFFFFE7A3),
    tertiary = ElectricCyan,
    onTertiary = ElectricCyanDark,
    tertiaryContainer = ElectricCyanContainer,
    onTertiaryContainer = Color(0xFFD0EEFF),
    background = AuroraBgDeep,
    onBackground = AuroraOnBg,
    surface = AuroraSurface,
    onSurface = AuroraOnBg,
    surfaceVariant = AuroraSurfaceVariant,
    onSurfaceVariant = AuroraOnMuted,
    outline = AuroraOutline,
    outlineVariant = AuroraOutlineSubtle,
    error = VividCoral,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = JewelEmerald,
    onPrimary = Color.White,
    primaryContainer = JewelEmeraldContainer,
    onPrimaryContainer = JewelEmeraldOnContainer,
    secondary = JewelAmber,
    onSecondary = Color.White,
    secondaryContainer = JewelAmberContainer,
    onSecondaryContainer = JewelAmberOnContainer,
    tertiary = JewelIndigo,
    onTertiary = Color.White,
    tertiaryContainer = JewelIndigoContainer,
    onTertiaryContainer = JewelIndigoOnContainer,
    background = PearlBg,
    onBackground = PearlOnBg,
    surface = PearlSurface,
    onSurface = PearlOnBg,
    surfaceVariant = PearlSurfaceVariant,
    onSurfaceVariant = PearlOnMuted,
    outline = PearlOutline,
    outlineVariant = PearlOutlineSubtle,
    error = Color(0xFFE11D48),
    onError = Color.White
)

val QuranDuelShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(34.dp)
)

@Composable
fun QuranDuelTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = QuranDuelTypography,
            shapes = QuranDuelShapes,
            content = content
        )
    }
}
