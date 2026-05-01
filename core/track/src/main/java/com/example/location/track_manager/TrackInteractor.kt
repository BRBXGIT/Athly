package com.example.location.track_manager

import android.location.Location
import com.example.location.common.LocationExceptionValue
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient

interface TrackInteractor {

    fun addSeconds(seconds: Long)
    fun updateDistance(meters: Float)
    fun addPathPoint(point: Location)
    fun updateTrackingState(state: TrackingState)
    suspend fun emitException(exception: LocationClient.LocationException)
    fun reset()
}