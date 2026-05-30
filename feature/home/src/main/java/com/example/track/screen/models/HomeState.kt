package com.example.track.screen.models

import androidx.compose.runtime.Immutable
import com.example.track.logic.controller.models.ControllerState
import com.example.track.logic.common.managers.exceptions.models.ExceptionsState
import com.example.track.logic.run.models.RunState
import com.example.track.logic.saved_runs.models.SavedRunsState

@Immutable
data class HomeState(
    val controllerState: ControllerState = ControllerState(),
    val runState: RunState = RunState(),
    val exceptionState: ExceptionsState = ExceptionsState(),
    val savedRunsState: SavedRunsState = SavedRunsState(),
)
