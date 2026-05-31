package com.example.track.logic.run.manager

import com.example.common.ui.effects.CommonUiEffect
import com.example.common.ui.snackbars.SnackbarEffect
import com.example.common.ui.snackbars.SnackbarSeverity
import com.example.domain.run.run.RunRepo
import com.example.domain.run.run.models.DomainLocationException
import com.example.domain.run.run.models.DomainRunState
import com.example.home.R
import com.example.track.logic.common.BaseHomeManager
import com.example.track.logic.common.mappers.toUiPathPoints
import com.example.track.logic.common.models.HomeUiEffect
import com.example.track.logic.run.models.RunState
import com.example.track.logic.run.models.UiRunState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class RunManagerImpl(
    private val runRepo: RunRepo,
    private val scope: CoroutineScope,
    private val onCommonUiEffect: (CommonUiEffect?) -> Unit,
    private val onLocalUiEffect: (HomeUiEffect?) -> Unit,
) : BaseHomeManager<RunState>(RunState()),
    RunManager {

    init {
        observeRunState()
        observeExceptions()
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
                        uiRunState = run.trackState.toUiRunState(),
                        pathPoints = run.pathPoints.toUiPathPoints(),
                    )
                }
            }
        }
    }

    private fun observeExceptions() {
        scope.launch {
            runRepo.exceptions.collect { exception ->
                when (exception) {
                    DomainLocationException.LowAccuracy -> {
                        onCommonUiEffect(
                            CommonUiEffect.ShowSnackbar(
                                SnackbarEffect(
                                    messageRes = R.string.low_accuracy_message,
                                    severity = SnackbarSeverity.Warning,
                                )
                            )
                        )
                    }
                    DomainLocationException.GpsDisabled -> {
                        onLocalUiEffect(HomeUiEffect.ShowGpsDialog)
                    }
                    null -> {
                        onCommonUiEffect(null)
                        onLocalUiEffect(null)
                    }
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