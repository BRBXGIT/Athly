package com.example.design_system.theme.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class AthlyAnimationTokens(
    val extraShort: Int = 100,
    val short: Int = 300,
    val medium: Int = 500,
    val long: Int = 700,
    val extraLong: Int = 900
)

data class AthlyDimensions(
    // Paddings
    val paddingExtraSmall: Dp = 4.dp,
    val paddingSmall: Dp = 8.dp,
    val paddingMedium: Dp = 16.dp,
    val paddingLarge: Dp = 24.dp,
    val paddingExtraLarge: Dp = 32.dp,

    // Spacers
    val spacingExtraSmall: Dp = 4.dp,
    val spacingSmall: Dp = 8.dp,
    val spacingMedium: Dp = 16.dp,
    val spacingLarge: Dp = 24.dp,
    val spacingExtraLarge: Dp = 32.dp,
)

val LocalAnimationTokens = staticCompositionLocalOf { AthlyAnimationTokens() }
val LocalDimensions = staticCompositionLocalOf { AthlyDimensions() }