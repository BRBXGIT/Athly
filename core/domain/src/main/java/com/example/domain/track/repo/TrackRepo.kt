package com.example.domain.track.repo

import com.example.domain.track.models.Track
import com.example.domain.track.models.TrackException
import kotlinx.coroutines.flow.Flow

interface TrackRepo {

    val track: Flow<Track>
    val exceptions: Flow<TrackException>

    fun startService()
    fun pauseService()
    fun stopService()
    fun restartLocation()
}