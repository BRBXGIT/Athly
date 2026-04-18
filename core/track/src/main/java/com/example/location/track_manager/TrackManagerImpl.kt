package com.example.location.track_manager

import android.location.Location
import com.example.location.common.TrackingState
import kotlinx.coroutines.flow.MutableStateFlow

class TrackManagerImpl : TrackManager {

    override val timeSeconds = MutableStateFlow(0L)
    override val distanceMeters = MutableStateFlow(0f)
    override val pathPoints = MutableStateFlow<List<Location>>(emptyList())
    override val trackingState = MutableStateFlow(TrackingState.STOPPED)
    
    override fun reset() {
        timeSeconds.value = 0L
        distanceMeters.value = 0f
        pathPoints.value = emptyList()
        trackingState.value = TrackingState.STOPPED
    }
}