package com.example.data.track

import android.content.Context
import android.content.Intent
import android.location.Location
import com.example.domain.track.models.track.DomainPathPoint
import com.example.domain.track.models.track.DomainTrack
import com.example.domain.track.models.DomainLocationException
import com.example.domain.track.models.track.DomainTrackState
import com.example.domain.track.repo.TrackRepo
import com.example.location.common.DataLocationException
import com.example.location.common.DataTrackState
import com.example.location.location_client.LocationClient
import com.example.location.track_manager.TrackDataSource
import com.example.location.track_service.TrackService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class TrackRepoImpl(
    private val context: Context,
    private val trackDataSource: TrackDataSource
) : TrackRepo {

    override val domainTrack: Flow<DomainTrack> = combine(
        flow = trackDataSource.timeSeconds,
        flow2 = trackDataSource.distanceMeters,
        flow3 = trackDataSource.pathPoints,
        flow4 = trackDataSource.trackState,
        flow5 = trackDataSource.accuracy,
    ) { time, distance, points, state, accuracy ->
        DomainTrack(
            timeSeconds = time,
            distanceMeters = distance,
            pathPoints = points.map { it.toPathPoint() },
            trackState = state.toDomainTrackState(),
            accuracy = accuracy,
        )
    }

    override val exceptions: Flow<DomainLocationException?>
        get() = trackDataSource.exceptions.map { it.toTrackException() }

    override fun startService() {
        sendCommand(TrackService.ACTION_START)
    }

    override fun continueOrPauseService() {
        sendCommand(TrackService.ACTION_PAUSE)
    }

    override fun stopService() {
        sendCommand(TrackService.ACTION_STOP)
    }

    override fun restartLocation() {
        sendCommand(TrackService.RESTART_LOCATION_CLIENT)
    }

    private fun sendCommand(action: String) {
        val intent = Intent(
            /* packageContext = */ context,
            /* cls = */ TrackService::class.java
        ).apply {
            this.action = action
        }
        context.startForegroundService(intent)
    }

    // Mappers
    private fun Location.toPathPoint(): DomainPathPoint =
        DomainPathPoint(
            latitude = this.latitude,
            longitude = this.longitude
        )

    private fun DataTrackState.toDomainTrackState(): DomainTrackState =
        when (this) {
            DataTrackState.TRACKING -> DomainTrackState.TRACKING
            DataTrackState.PAUSED -> DomainTrackState.PAUSED
            DataTrackState.STOPPED -> DomainTrackState.STOPPED
        }

    private fun LocationClient.Exception?.toTrackException(): DomainLocationException? =
        when (this?.value) {
            DataLocationException.GpsDisabled -> DomainLocationException.GpsDisabled
            DataLocationException.LowAccuracy -> DomainLocationException.LowAccuracy
            null -> null
        }
}