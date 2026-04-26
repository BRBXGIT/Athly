package com.example.domain.track.repo

import com.example.domain.track.models.Track
import kotlinx.coroutines.flow.Flow

interface TrackRepo {

    val track: Flow<Track>

    fun startService()
    fun pauseService()
    fun stopService()
}