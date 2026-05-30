package com.example.location.track_manager

import android.location.Location
import com.example.location.common.DataLocationException
import com.example.location.common.DataTrackState
import com.example.location.location_client.LocationClient

interface TrackInteractor {

    fun updateTrackingState(state: DataTrackState)
    fun reset()
    suspend fun tickTimer(onUpdate: () -> Unit)
    suspend fun updateException(exception: DataLocationException)
    suspend fun processLocation(location: Location)
}