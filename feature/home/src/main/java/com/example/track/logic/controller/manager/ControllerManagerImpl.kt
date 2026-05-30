package com.example.track.logic.controller.manager

import com.example.track.logic.controller.models.ControllerState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

internal class ControllerManagerImpl : ControllerManager {

    private val _state = MutableStateFlow(ControllerState())
    override val state = _state.asStateFlow()

    override fun toggleControllerLock() {
        _state.update { it.toggleControllerLock() }
    }
}