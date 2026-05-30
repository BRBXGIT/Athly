@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.example.track.ui_components

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.icons.AthlyIcons
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mMotionScheme
import com.example.track.logic.track.models.UiTrackState
import com.example.track.screen.models.HomeIntent

@Composable
internal fun ControllerButtons(
    modifier: Modifier = Modifier,
    uiTrackState: UiTrackState,
    onIntent: (HomeIntent) -> Unit,
    isControllerLocked: Boolean,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(mDimens.paddingSmall),
        modifier = modifier
    ) {
        val additionalButtonsVisible = uiTrackState != UiTrackState.STOPPED
        val paused = uiTrackState == UiTrackState.PAUSED
        ControllerButton(
            visible = additionalButtonsVisible,
            icon = if (paused) AthlyIcons.Outlined.Play else AthlyIcons.Outlined.Pause,
            checked = paused,
            enabled = !isControllerLocked,
            onClick = { onIntent(HomeIntent.ContinueOrPauseTraining) }
        )

        ControllerButton(
            icon = if (uiTrackState == UiTrackState.STOPPED) {
                AthlyIcons.Outlined.Run
            } else {
                if (isControllerLocked) AthlyIcons.Outlined.Lock else AthlyIcons.Outlined.Unlocked
            },
            checked = uiTrackState != UiTrackState.STOPPED && isControllerLocked,
            onClick = {
                if (uiTrackState == UiTrackState.STOPPED) {
                    onIntent(HomeIntent.StartTraining)
                } else {
                    onIntent(HomeIntent.ToggleControllerLock)
                }
            }
        )

        ControllerButton(
            visible = additionalButtonsVisible,
            icon = AthlyIcons.Outlined.Stop,
            onClick = { onIntent(HomeIntent.StopTraining) },
            enabled = !isControllerLocked
        )
    }
}

@Composable
private fun ControllerButton(
    @DrawableRes icon: Int,
    visible: Boolean = true,
    checked: Boolean = false,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    val padding by animateDpAsState(
        targetValue = if (checked) mDimens.paddingLarge else mDimens.paddingMedium,
        animationSpec = mMotionScheme.fastSpatialSpec(), label = "padding"
    )
    val shapeSize by animateDpAsState(
        targetValue = if (checked) 16.dp else 12.dp,
        animationSpec = mMotionScheme.fastSpatialSpec(), label = "shape"
    )
    val containerColor by animateColorAsState(
        targetValue = if (checked) mColors.primary else mColors.primaryContainer,
        animationSpec = mMotionScheme.fastEffectsSpec(), label = "container"
    )
    val contentColor by animateColorAsState(
        targetValue = if (enabled) {
            if (checked) mColors.onPrimary else mColors.onPrimaryContainer
        } else {
            if (checked) mColors.onPrimary.copy(alpha = 0.5f) else mColors.onPrimaryContainer.copy(alpha = 0.5f)
        },
        animationSpec = mMotionScheme.fastEffectsSpec(), label = "content"
    )

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(250)),
        exit = fadeOut(tween(250)),
    ) {
        Surface(
            contentColor = contentColor,
            color = containerColor,
            onClick = onClick,
            shape = RoundedCornerShape(shapeSize),
            enabled = enabled,
            shadowElevation = if (checked) 4.dp else 0.dp
        ) {
            AthlyIcon(
                icon = icon,
                modifier = Modifier
                    .padding(padding)
                    .size(32.dp)
            )
        }
    }
}

@Preview
@Composable
private fun ControllerButtonPreview() {
    AthlyTheme {
        Box {
            ControllerButtons(
                uiTrackState = UiTrackState.TRACKING,
                onIntent = {},
                isControllerLocked = false
            )
        }
    }
}