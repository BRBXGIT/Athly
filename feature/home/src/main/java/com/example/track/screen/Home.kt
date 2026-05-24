@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.track.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.track.logic.track.models.murmanskRoute
import com.example.track.screen.models.HomeIntent
import com.example.track.screen.models.HomeState
import com.example.track.ui_components.ControllerButtons
import com.example.track.ui_components.Map
import com.example.track.ui_components.TimeAndDistance

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(
    state: HomeState,
    snackbarHostState: SnackbarHostState,
    onIntent: (HomeIntent) -> Unit,
) {
    BottomSheetScaffold(
        sheetPeekHeight = 128.dp,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        sheetContent = {
            Box(
                modifier = Modifier
                    .systemBarsPadding()
                    .fillMaxHeight(0.6f)
            ) {
                val mediumPadding = mDimens.paddingMedium
                LazyColumn(
                    contentPadding = PaddingValues(
                        top = mediumPadding,
                        bottom = mediumPadding,
                    )
                ) {
                    items(100) {
                        Text(
                            text = it.toString()
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        Map(
            pathPoints = murmanskRoute,
            accuracy = state.trackState.accuracy,
            modifier = Modifier
                .fillMaxSize()
                .background(mColors.background)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val mediumPadding = mDimens.paddingMedium
            val topPadding = WindowInsets
                .systemBars
                .asPaddingValues()
                .calculateTopPadding() + mediumPadding
            TimeAndDistance(
                meters = state.trackState.distanceMeters,
                seconds = state.trackState.timeSeconds,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(
                        top = topPadding,
                        end = mediumPadding
                    )
            )

            ControllerButtons(
                uiTrackState = state.trackState.trackState,
                onIntent = onIntent,
                isControllerLocked = state.controllerState.isControllerLocked,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = mDimens.paddingExtraLarge)
            )
        }
    }
}