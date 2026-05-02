@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.track.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mShapes
import com.example.track.components.ControllerButtons
import com.example.track.components.Map
import com.example.track.components.TimeAndDistance

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(
    state: HomeState,
    snackbarHostState: SnackbarHostState,
    onIntent: (HomeIntent) -> Unit,
) {
    BottomSheetScaffold(
        sheetShape = mShapes.medium,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        sheetContent = {
            Box(Modifier.navigationBarsPadding()) {

            }
        },
    ) { innerPadding ->
        Map(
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
                meters = state.track.distanceMeters,
                seconds = state.track.timeSeconds,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(
                        top = topPadding,
                        end = mediumPadding
                    )
            )

            ControllerButtons(
                trackState = state.track.trackState,
                onIntent = onIntent,
                isControllerLocked = state.isControllerLocked,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = mDimens.paddingExtraLarge)
            )
        }
    }
}