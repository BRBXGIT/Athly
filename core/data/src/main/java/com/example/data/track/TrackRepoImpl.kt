package com.example.data.track

import android.content.Context
import android.content.Intent
import android.location.Location
import com.example.domain.track.models.PathPoint
import com.example.domain.track.models.Track
import com.example.domain.track.models.TrackException
import com.example.domain.track.models.TrackState
import com.example.domain.track.repo.TrackRepo
import com.example.location.common.LocationException
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient
import com.example.location.track_manager.TrackDataSource
import com.example.location.track_service.TrackService
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class TrackRepoImpl(
    private val context: Context,
    private val trackDataSource: TrackDataSource
) : TrackRepo {

    override val track: Flow<Track> = combine(
        flow = trackDataSource.timeSeconds,
        flow2 = trackDataSource.distanceMeters,
        flow3 = trackDataSource.pathPoints,
        flow4 = trackDataSource.trackingState,
    ) { time, distance, points, state ->
        Track(
            timeSeconds = time,
            distanceMeters = distance,
            pathPoints = points.map { it.toPathPoint() }.toImmutableList(),
            trackState = state.toTrackState(),
        )
    }

    override val exceptions: Flow<TrackException>
        get() = trackDataSource.exception.map { it.toTrackException() }

    override fun startService() {
        sendCommand(TrackService.ACTION_START)
    }

    override fun pauseService() {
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
    private fun Location.toPathPoint(): PathPoint =
        PathPoint(
            latitude = this.latitude,
            longitude = this.longitude
        )

    private fun TrackingState.toTrackState(): TrackState =
        when (this) {
            TrackingState.TRACKING -> TrackState.TRACKING
            TrackingState.PAUSED -> TrackState.PAUSED
            TrackingState.STOPPED -> TrackState.STOPPED
        }

    private fun LocationClient.Exception.toTrackException(): TrackException =
        when (this.value) {
            LocationException.NetworkDisabled -> TrackException.NetworkDisabled
            LocationException.GpsDisabled -> TrackException.GpsDisabled
            LocationException.AllDisabled -> TrackException.AllDisabled
        }
}