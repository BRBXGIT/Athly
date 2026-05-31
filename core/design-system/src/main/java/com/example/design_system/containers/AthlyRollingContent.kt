package com.example.design_system.containers

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.design_system.theme.theme.mAnimationTokens

@Composable
fun <S : Comparable<S>> AthlyRollingContent(
    modifier: Modifier = Modifier,
    targetState: S,
    content: @Composable AnimatedContentScope.(targetState: S) -> Unit
) {
    val animationTokens = mAnimationTokens

    AnimatedContent(
        modifier = modifier,
        targetState = targetState,
        label = "RollingContent",
        transitionSpec = {
            val isForward = targetState > initialState

            if (isForward) {
                (slideInVertically(tween(animationTokens.short)) { it } + fadeIn())
                    .togetherWith(slideOutVertically(tween(animationTokens.short)) { -it } + fadeOut())
            } else {
                (slideInVertically(tween(animationTokens.short)) { -it } + fadeIn())
                    .togetherWith(slideOutVertically(tween(animationTokens.short)) { it } + fadeOut())
            }.using(SizeTransform(clip = false))
        },
        content = content
    )
}