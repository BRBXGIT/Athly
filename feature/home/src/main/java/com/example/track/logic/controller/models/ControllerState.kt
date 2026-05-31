package com.example.track.logic.controller.models

import androidx.compose.runtime.Immutable

@Immutable
data class ControllerState(
    val isControllerLocked: Boolean = false,
)