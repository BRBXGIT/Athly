package com.example.data.track.repo

import android.content.Context
import android.content.Intent
import android.location.Location
import android.os.Build
import com.example.location.common.TrackingState
import com.example.location.track_manager.TrackManager
import com.example.location.track_service.TrackService
import kotlinx.coroutines.flow.StateFlow

class TrackRepoImpl(
    private val context: Context,
    trackManager: TrackManager
) : TrackRepo {

    override val timeSeconds: StateFlow<Long> =
        trackManager.timeSeconds
    override val distanceMeters: StateFlow<Float> =
        trackManager.distanceMeters
    override val pathPoints: StateFlow<List<Location>> =
        trackManager.pathPoints
    override val trackingState: StateFlow<TrackingState> =
        trackManager.trackingState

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
}