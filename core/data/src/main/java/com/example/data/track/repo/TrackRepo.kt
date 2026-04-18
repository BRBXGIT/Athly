package com.example.data.track.repo

import android.location.Location
import com.example.location.common.TrackingState
import kotlinx.coroutines.flow.StateFlow

interface TrackRepo {

    val timeSeconds: StateFlow<Long>
    val distanceMeters: StateFlow<Float>
    val pathPoints: StateFlow<List<Location>>
    val trackingState: StateFlow<TrackingState>

    fun startService()
    fun pauseService()
    fun stopService()
}