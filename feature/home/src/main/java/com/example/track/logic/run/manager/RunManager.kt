package com.example.track.logic.run.manager

import com.example.track.logic.run.models.RunState
import kotlinx.coroutines.flow.StateFlow

internal interface RunManager {

    val state: StateFlow<RunState>

    fun startTraining()
    fun continueOrPauseTraining()
    fun stopTraining()
    fun restartLocation()
}