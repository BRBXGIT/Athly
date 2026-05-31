package com.example.track.ui_components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.common.common.formatters.formatDate
import com.example.common.common.formatters.formatDistanceKM
import com.example.common.common.formatters.formatTimeHMS
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mShapes
import com.example.design_system.theme.theme.mTypography
import com.example.track.logic.run.models.UiRunState
import com.example.track.logic.saved_runs.models.SavedRunsState
import com.example.track.logic.saved_runs.models.UiSavedRun
import com.example.track.screen.models.HomeIntent
import kotlinx.collections.immutable.persistentListOf

@Composable
fun SavedRunsContent(
    modifier: Modifier = Modifier,
    savedRunsState: SavedRunsState,
    uiRunState: UiRunState,
    onIntent: (HomeIntent) -> Unit,
) {
    Box(modifier) {
        val mediumPadding = mDimens.paddingMedium
        val navBarPadding = WindowInsets.systemBars.asPaddingValues().calculateBottomPadding()
        LazyColumn(
            contentPadding = PaddingValues(
                top = mediumPadding,
                bottom = navBarPadding + mediumPadding,
                end = mediumPadding,
                start = mediumPadding,
            ),
            verticalArrangement = Arrangement.spacedBy(mediumPadding)
        ) {
            items(
                items = savedRunsState.runs,
                key = { uiRun -> uiRun.id ?: uiRun.date },
            ) { uiRun ->
                val selected = savedRunsState.selectedRun?.id == uiRun.id
                SavedRunItem(
                    run = uiRun,
                    selected = selected,
                    onIntent = onIntent,
                    enabled = uiRunState == UiRunState.STOPPED,
                )
            }
        }
    }
}

@Composable
private fun SavedRunItem(
    enabled: Boolean,
    run: UiSavedRun,
    selected: Boolean,
    onIntent: (HomeIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val selectedColor by animateColorAsState(
        targetValue = if (selected) mColors.primary else mColors.surface,
    )
    val selectedBorder by animateDpAsState(
        targetValue = if (selected) 2.dp else 0.dp,
    )
    val enabledAlpha by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.5f
    )
    Surface(
        enabled = enabled,
        onClick = {
            if (selected) {
                onIntent(HomeIntent.DropSelected)
            } else {
                onIntent(HomeIntent.SelectRun(run.id))
            }
        },
        shape = mShapes.small,
        color = mColors.surface,
        shadowElevation = 1.dp,
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer { alpha = enabledAlpha }
            .border(
                width = selectedBorder,
                color = selectedColor,
                shape = mShapes.small,
            ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = mDimens.paddingMedium,
                    vertical = 12.dp,
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row {
                    Text(
                        text = run.distanceMeters.formatDistanceKM(),
                        style = mTypography.titleLarge,
                        color = mColors.primary,
                        modifier = Modifier.alignByBaseline()
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "км",
                        style = mTypography.bodyMedium,
                        color = mColors.onSurfaceVariant,
                        modifier = Modifier.alignByBaseline()
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = run.timeSeconds.formatTimeHMS(),
                    style = mTypography.bodyMedium,
                    color = mColors.onSurfaceVariant
                )
            }

            Text(
                text = run.date.formatDate(),
                style = mTypography.labelMedium,
                color = mColors.onSurfaceVariant
            )
        }
    }
}
@Preview
@Composable
private fun SavedRunsContentPreview() {
    AthlyTheme {
        SavedRunsContent(
            savedRunsState = SavedRunsState(
                runs = persistentListOf(
                    UiSavedRun(
                        id = 1,
                        timeSeconds = 3450L,
                        distanceMeters = 12450f,
                        date = System.currentTimeMillis(),
                        pathPoints = persistentListOf()
                    ),
                    UiSavedRun(
                        id = 2,
                        timeSeconds = 1845L,
                        distanceMeters = 5120f,
                        date = System.currentTimeMillis() - (86400000L * 2),
                        pathPoints = persistentListOf()
                    )
                ),
                selectedRun = null,
            ),
            onIntent = {},
            uiRunState = UiRunState.STOPPED
        )
    }
}