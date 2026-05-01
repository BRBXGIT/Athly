package com.example.location.track_manager

import android.location.Location
import com.example.location.common.LocationExceptionValue
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface TrackDataSource {

    val timeSeconds: StateFlow<Long>
    val distanceMeters: StateFlow<Float>
    val pathPoints: StateFlow<List<Location>>
    val trackingState: StateFlow<TrackingState>
    val exception: Flow<LocationClient.LocationException>
}