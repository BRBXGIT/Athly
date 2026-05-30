package com.example.location.track_manager

import android.location.Location
import com.example.location.common.DataLocationException
import com.example.location.common.DataTrackState
import kotlinx.coroutines.flow.StateFlow

interface TrackDataSource {

    val timeSeconds: StateFlow<Long>
    val distanceMeters: StateFlow<Float>
    val accuracy: StateFlow<Float>
    val pathPoints: StateFlow<List<Location>>
    val trackState: StateFlow<DataTrackState>
    val currentException: StateFlow<DataLocationException?>
}