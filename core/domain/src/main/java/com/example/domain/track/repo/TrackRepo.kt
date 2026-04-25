package com.example.domain.track.repo

import com.example.domain.track.models.PathPoint
import com.example.domain.track.models.TrackState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface TrackRepo {

    val timeSeconds: Flow<Long>
    val distanceMeters: Flow<Float>
    val pathPoints: Flow<List<PathPoint>>
    val trackState: Flow<TrackState>

    fun startService()
    fun pauseService()
    fun stopService()
}