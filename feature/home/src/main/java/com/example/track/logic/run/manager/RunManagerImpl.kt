package com.example.track.logic.run.manager

import com.example.domain.run.run.RunRepo
import com.example.domain.run.run.models.DomainRunState
import com.example.track.logic.common.managers.BaseHomeManager
import com.example.track.logic.common.mappers.toUiPathPoints
import com.example.track.logic.run.models.RunState
import com.example.track.logic.run.models.UiRunState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class RunManagerImpl(
    private val runRepo: RunRepo,
    private val scope: CoroutineScope,
) : BaseHomeManager<RunState>(RunState()),
    RunManager {

    init {
        observeRunState()
    }

    override fun startTraining() {
        runRepo.startService()
    }

    override fun continueOrPauseTraining() {
        runRepo.continueOrPauseService()
    }

    override fun stopTraining() {
        runRepo.stopService()
    }

    override fun restartLocation() {
        runRepo.restartLocation()
    }

    private fun observeRunState() {
        scope.launch {
            runRepo.domainRun.collect { run ->
                _state.update { state ->
                    state.copy(
                        timeSeconds = run.timeSeconds,
                        distanceMeters = run.distanceMeters,
                        accuracy = run.accuracy.toDouble(),
                        trackState = run.trackState.toUiRunState(),
                        pathPoints = run.pathPoints.toUiPathPoints(),
                    )
                }
            }
        }
    }

    // Mappers
    private fun DomainRunState.toUiRunState() =
        when (this) {
            DomainRunState.TRACKING -> UiRunState.TRACKING
            DomainRunState.PAUSED -> UiRunState.PAUSED
            DomainRunState.STOPPED -> UiRunState.STOPPED
        }
}