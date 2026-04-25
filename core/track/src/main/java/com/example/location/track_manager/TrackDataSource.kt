package com.example.location.track_manager

import android.location.Location
import com.example.location.common.TrackingState
import kotlinx.coroutines.flow.StateFlow

interface TrackDataSource {

    val timeSeconds: StateFlow<Long>
    val distanceMeters: StateFlow<Float>
    val pathPoints: StateFlow<List<Location>>
    val trackingState: StateFlow<TrackingState>
}