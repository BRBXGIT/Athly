package com.example.track.logic.controller.manager

import com.example.track.logic.controller.models.ControllerState
import kotlinx.coroutines.flow.StateFlow

internal interface ControllerManager {

    val state: StateFlow<ControllerState>

    fun toggleControllerLock()
}