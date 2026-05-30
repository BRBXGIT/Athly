package com.example.track.logic.track.manager

import com.example.track.logic.track.models.TrackState
import kotlinx.coroutines.flow.StateFlow

internal interface TrackManager {

    val state: StateFlow<TrackState>

    fun startTraining()
    fun continueOrPauseTraining()
    fun stopTraining()
    fun restartLocation()
}