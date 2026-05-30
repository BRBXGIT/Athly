package com.example.data.run

import android.content.Context
import android.content.Intent
import android.location.Location
import com.example.domain.run.common.DomainPathPoint
import com.example.domain.run.run.models.DomainRun
import com.example.domain.run.run.models.DomainLocationException
import com.example.domain.run.run.models.DomainRunState
import com.example.domain.run.run.RunRepo
import com.example.location.common.DataLocationException
import com.example.location.common.DataRunState
import com.example.location.run_manager.RunDataSource
import com.example.location.run_service.RunService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

internal class RunRepoImpl(
    private val context: Context,
    runDataSource: RunDataSource
) : RunRepo {

    override val domainRun: Flow<DomainRun> = combine(
        flow = runDataSource.timeSeconds,
        flow2 = runDataSource.distanceMeters,
        flow3 = runDataSource.pathPoints,
        flow4 = runDataSource.trackState,
        flow5 = runDataSource.accuracy,
    ) { time, distance, points, state, accuracy ->
        DomainRun(
            timeSeconds = time,
            distanceMeters = distance,
            pathPoints = points.map { it.toPathPoint() },
            trackState = state.toDomainTrackState(),
            accuracy = accuracy,
        )
    }

    override val exceptions: Flow<DomainLocationException?> =
        runDataSource.currentException.map { it.toDomainTrackException() }

    override fun startService() {
        sendCommand(RunService.ACTION_START)
    }

    override fun continueOrPauseService() {
        sendCommand(RunService.ACTION_PAUSE)
    }

    override fun stopService() {
        sendCommand(RunService.ACTION_STOP)
    }

    override fun restartLocation() {
        sendCommand(RunService.RESTART_LOCATION_CLIENT)
    }

    private fun sendCommand(action: String) {
        val intent = Intent(
            /* packageContext = */ context,
            /* cls = */ RunService::class.java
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

    private fun DataRunState.toDomainTrackState(): DomainRunState =
        when (this) {
            DataRunState.TRACKING -> DomainRunState.TRACKING
            DataRunState.PAUSED -> DomainRunState.PAUSED
            DataRunState.STOPPED -> DomainRunState.STOPPED
        }

    private fun DataLocationException?.toDomainTrackException(): DomainLocationException? =
        when (this) {
            DataLocationException.GpsDisabled -> DomainLocationException.GpsDisabled
            DataLocationException.LowAccuracy -> DomainLocationException.LowAccuracy
            null -> null
        }
}