package com.example.location.track_manager

import android.location.Location
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient

interface TrackInteractor {

    fun processLocaiton(location: Location)
    fun updateTrackingState(state: TrackingState)
    fun reset()
    suspend fun tickTimer(onUpdate: () -> Unit)
    suspend fun emitException(exception: LocationClient.Exception)
}