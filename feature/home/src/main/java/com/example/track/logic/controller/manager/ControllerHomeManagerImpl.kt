package com.example.track.logic.controller.manager

import com.example.track.logic.common.BaseHomeManager
import com.example.track.logic.controller.models.ControllerState
import kotlinx.coroutines.flow.update

internal class ControllerHomeManagerImpl :
    BaseHomeManager<ControllerState>(ControllerState()),
    ControllerManager {

    override fun toggleControllerLock() {
        _state.update { it.copy(isControllerLocked = !it.isControllerLocked) }
    }
}