package com.example.track.screen.models

import androidx.compose.runtime.Immutable
import com.example.track.logic.controller.models.ControllerState
import com.example.track.logic.exceptions.models.ExceptionsState
import com.example.track.logic.track.models.TrackState

@Immutable
data class HomeState(
    val controllerState: ControllerState = ControllerState(),
    val trackState: TrackState = TrackState(),
    val exceptionState: ExceptionsState = ExceptionsState(),
)
