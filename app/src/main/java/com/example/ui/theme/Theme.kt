package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CashStageColorScheme = darkColorScheme(
    primary = CashGold,
    onPrimary = Color.Black,
    primaryContainer = CashGoldDark,
    onPrimaryContainer = Color.White,
    secondary = BattleCyan,
    onSecondary = Color.Black,
    secondaryContainer = BattleCyanDark,
    onSecondaryContainer = Color.White,
    tertiary = BattleRed,
    onTertiary = Color.White,
    tertiaryContainer = BattleRedDark,
    onTertiaryContainer = Color.White,
    background = DarkObsidian,
    onBackground = TextPrimary,
    surface = CharcoalSurface,
    onSurface = TextPrimary,
    surfaceVariant = GraphiteCard,
    onSurfaceVariant = TextSecondary,
    outline = BorderHighlight,
    outlineVariant = CarbonPanel
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Always enforce Cash Stage's iconic gold & dark stage theme
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CashStageColorScheme,
        typography = Typography,
        content = content
    )
}
