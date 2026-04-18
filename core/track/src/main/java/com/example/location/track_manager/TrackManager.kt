package com.example.location.track_manager

import android.location.Location
import com.example.location.common.TrackingState
import kotlinx.coroutines.flow.MutableStateFlow

interface TrackManager {

    val timeSeconds: MutableStateFlow<Long>
    val distanceMeters: MutableStateFlow<Float>
    val pathPoints: MutableStateFlow<List<Location>>
    val trackingState: MutableStateFlow<TrackingState>

    fun reset()
}