package com.example.track.logic.common.managers.exceptions.manager

import com.example.track.logic.common.managers.exceptions.models.ExceptionsState
import com.example.track.logic.common.models.UiException
import kotlinx.coroutines.flow.StateFlow

internal interface ExceptionsManager {

    val state: StateFlow<ExceptionsState>

    fun sendException(exception: UiException)
}