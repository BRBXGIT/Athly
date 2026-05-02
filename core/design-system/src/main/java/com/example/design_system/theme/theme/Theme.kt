@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.example.design_system.theme.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.design_system.theme.colors.DarkGreenAppleScheme
import com.example.design_system.theme.colors.DarkLavenderScheme
import com.example.design_system.theme.colors.LightGreenAppleScheme
import com.example.design_system.theme.colors.LightLavenderScheme

/**
 * The primary [MaterialTheme] wrapper for the LibertyFlow application.
 * * This theme manages:
 * 1. **Color Schemes**: Supports dynamic Material Ui colors (Android 12+) and a variety of
 * custom preset schemes.
 * 2. **Motion**: Toggles between standard and expressive motion schemes.
 * 3. **Custom Tokens**: Provides [LocalDimensions] and [LocalAnimationTokens] via
 * [CompositionLocalProvider] for use in lower-level composables.
 *
 * @param animationTokens Custom motion and timing values for the application.
 * @param dimensions Custom spacing, sizing, and layout constants.
 * @param content The composable UI hierarchy that will inherit this theme.
 */
@Composable
fun AthlyTheme(
    // Dimens
    animationTokens: LibertyFlowAnimationTokens = LibertyFlowAnimationTokens(),
    dimensions: LibertyFlowDimensions = LibertyFlowDimensions(),
    // Content
    content: @Composable () -> Unit
) {
    val colorScheme = if (isSystemInDarkTheme()) DarkLavenderScheme else LightLavenderScheme

    CompositionLocalProvider(
        LocalDimensions provides dimensions,
        LocalAnimationTokens provides animationTokens
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content,
            motionScheme = MotionScheme.expressive()
        )
    }
}

// Quick access to theme values
val mColors @Composable get() = MaterialTheme.colorScheme
val mTypography @Composable get() = MaterialTheme.typography
val mShapes @Composable get() = MaterialTheme.shapes
val mMotionScheme @Composable get() = MaterialTheme.motionScheme
val mDimens @Composable get() = LocalDimensions.current
val mAnimationTokens @Composable get() = LocalAnimationTokens.current