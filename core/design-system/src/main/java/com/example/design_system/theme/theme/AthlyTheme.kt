@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.example.design_system.theme.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.design_system.theme.colors.DarkLavenderScheme
import com.example.design_system.theme.colors.LightLavenderScheme

@Composable
fun AthlyTheme(
    // Dimens
    animationTokens: AthlyAnimationTokens = AthlyAnimationTokens(),
    dimensions: AthlyDimensions = AthlyDimensions(),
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