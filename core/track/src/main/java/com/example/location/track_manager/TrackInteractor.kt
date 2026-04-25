package com.example.location.track_manager

import android.location.Location
import com.example.location.common.TrackingState

interface TrackInteractor {

    fun addSeconds(seconds: Long)
    fun updateDistance(meters: Float)
    fun addPathPoint(point: Location)
    fun updateTrackingState(state: TrackingState)
    fun reset()
}