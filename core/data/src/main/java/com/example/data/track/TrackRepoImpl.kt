package com.example.data.track

import android.content.Context
import android.content.Intent
import android.location.Location
import com.example.domain.track.models.PathPoint
import com.example.domain.track.models.TrackState
import com.example.domain.track.repo.TrackRepo
import com.example.location.common.TrackingState
import com.example.location.track_manager.TrackDataSource
import com.example.location.track_service.TrackService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TrackRepoImpl(
    private val context: Context,
    trackDataSource: TrackDataSource
) : TrackRepo {

    override val timeSeconds: Flow<Long> =
        trackDataSource.timeSeconds
    override val distanceMeters: Flow<Float> =
        trackDataSource.distanceMeters
    override val pathPoints: Flow<List<PathPoint>> =
        trackDataSource.pathPoints.map { list -> list.map { it.toPathPoint() } }
    override val trackState: Flow<TrackState> =
        trackDataSource.trackingState.map { it.toTrackState() }

    override fun startService() {
        sendCommand(TrackService.ACTION_START)
    }

    override fun pauseService() {
        sendCommand(TrackService.ACTION_PAUSE)
    }

    override fun stopService() {
        sendCommand(TrackService.ACTION_STOP)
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
}