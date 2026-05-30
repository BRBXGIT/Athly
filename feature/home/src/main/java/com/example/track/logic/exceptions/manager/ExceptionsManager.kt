package com.example.track.logic.exceptions.manager

import com.example.track.logic.exceptions.models.ExceptionsState
import kotlinx.coroutines.flow.StateFlow

internal interface ExceptionsManager {

    val exceptionsState: StateFlow<ExceptionsState>
}