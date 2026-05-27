package com.example.domain.track.repo

import com.example.domain.track.models.track.DomainTrack
import com.example.domain.track.models.DomainLocationException
import kotlinx.coroutines.flow.Flow

interface TrackRepo {

    val domainTrack: Flow<DomainTrack>
    val exceptions: Flow<DomainLocationException?>

    fun startService()
    fun continueOrPauseService()
    fun stopService()
    fun restartLocation()
}