package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = DarkEmeraldPrimary,
    onPrimary = DarkOnEmeraldPrimary,
    primaryContainer = DarkEmeraldContainer,
    onPrimaryContainer = DarkOnEmeraldContainer,
    secondary = DarkGoldSecondary,
    onSecondary = DarkOnGoldSecondary,
    secondaryContainer = DarkGoldContainer,
    onSecondaryContainer = DarkOnGoldContainer,
    tertiary = DarkSapphireTertiary,
    onTertiary = DarkOnSapphireTertiary,
    tertiaryContainer = DarkSapphireContainer,
    onTertiaryContainer = DarkOnSapphireContainer,
    background = MidnightBackground,
    onBackground = OnMidnight,
    surface = ObsidianSurface,
    onSurface = OnMidnight,
    surfaceVariant = SlateSurfaceVariant,
    onSurfaceVariant = OnSlateVariant,
    outline = DarkOutline,
    outlineVariant = SlateSurfaceVariant
)

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = OnEmeraldPrimary,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = GoldSecondary,
    onSecondary = OnGoldSecondary,
    secondaryContainer = GoldContainer,
    onSecondaryContainer = OnGoldContainer,
    tertiary = SapphireTertiary,
    onTertiary = OnSapphireTertiary,
    tertiaryContainer = SapphireContainer,
    onTertiaryContainer = OnSapphireContainer,
    background = ParchmentBackground,
    onBackground = OnParchment,
    surface = IvorySurface,
    onSurface = OnParchment,
    surfaceVariant = SandstoneSurfaceVariant,
    onSurfaceVariant = OnSandstoneVariant,
    outline = OutlineWarm,
    outlineVariant = OutlineSubtle
)

val QuranDuelShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun QuranDuelTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Keep dynamicColor false by default so the emerald & gold Quranic theme stays consistent,
    // while optionally supporting dynamic colors if enabled by user preference.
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

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = QuranDuelTypography,
            shapes = QuranDuelShapes,
            content = content
        )
    }
}
