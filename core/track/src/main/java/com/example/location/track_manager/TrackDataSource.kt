package com.example.location.track_manager

import android.location.Location
import com.example.location.common.DataLocationException
import com.example.location.common.DataTrack
import com.example.location.common.DataTrackState
import com.example.location.location_client.LocationClient
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

interface TrackDataSource {

    val timeSeconds: StateFlow<Long>
    val distanceMeters: StateFlow<Float>
    val accuracy: StateFlow<Float>
    val pathPoints: StateFlow<List<Location>>
    val trackState: StateFlow<DataTrackState>
    val exceptions: SharedFlow<DataLocationException?>
}