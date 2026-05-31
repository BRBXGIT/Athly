package com.example.track.screen

import androidx.lifecycle.viewModelScope
import com.example.common.flow_utils.stateInLazily
import com.example.common.vm_utils.BaseMVIVM
import com.example.domain.run.run.RunRepo
import com.example.domain.run.saved.SavedRunsRepo
import com.example.track.logic.controller.manager.ControllerManager
import com.example.track.logic.controller.manager.ControllerHomeManagerImpl
import com.example.track.logic.common.managers.exceptions.manager.ExceptionsManager
import com.example.track.logic.common.managers.exceptions.manager.ExceptionsManagerImpl
import com.example.track.logic.run.manager.RunManager
import com.example.track.logic.run.manager.RunManagerImpl
import com.example.track.logic.saved_runs.manager.SavedRunsManager
import com.example.track.logic.saved_runs.manager.SavedRunsManagerImpl
import com.example.track.logic.saved_runs.models.UiSavedRun
import com.example.track.screen.models.HomeIntent
import com.example.track.screen.models.HomeState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.combine

internal class HomeVM(
    runRepo: RunRepo,
    savedRunsRepo: SavedRunsRepo,
    dispatchedIo: CoroutineDispatcher,
) : BaseMVIVM<HomeState, HomeIntent, Unit>(
    initialState = HomeState(),
) {
    private val controllerManager: ControllerManager = ControllerHomeManagerImpl()
    private val runManager: RunManager = RunManagerImpl(runRepo, viewModelScope)
    private val exceptionsManager: ExceptionsManager = ExceptionsManagerImpl(runRepo, viewModelScope)
    private val savedRunsManager: SavedRunsManager = SavedRunsManagerImpl(
        savedRunsRepo = savedRunsRepo,
        scope = viewModelScope,
        dispatcherIo = dispatchedIo,
        exceptionsManager = exceptionsManager,
    )

    override val state = combine(
        flow = runManager.state,
        flow2 = controllerManager.state,
        flow3 = exceptionsManager.state,
        flow4 = savedRunsManager.state,
    ) { trackState, controllerState, exceptionsState, savedRunsState ->
        HomeState(
            runState = trackState,
            controllerState = controllerState,
            exceptionState = exceptionsState,
            savedRunsState = savedRunsState,
        )
    }.stateInLazily(HomeState())

    override fun onIntent(intent: HomeIntent) {
        when (intent) {
            // Run
            HomeIntent.ContinueOrPauseTraining -> runManager.continueOrPauseTraining()
            HomeIntent.StopTraining -> runManager.stopTraining()
            HomeIntent.RestartLocation -> runManager.restartLocation()
            HomeIntent.StartTraining -> {
                runManager.startTraining()
                controllerManager.toggleControllerLock()
            }
            // Controller
            HomeIntent.ToggleControllerLock -> controllerManager.toggleControllerLock()
            // Saved runs
            HomeIntent.AddRun -> savedRunsManager.upsertRun(
                run = UiSavedRun(
                    timeSeconds = _state.value.runState.timeSeconds,
                    distanceMeters = _state.value.runState.distanceMeters,
                    pathPoints = _state.value.runState.pathPoints,
                    date = System.currentTimeMillis(),
                )
            )
            HomeIntent.DropSelected -> savedRunsManager.dropSelectedRun()
            is HomeIntent.SelectRun -> savedRunsManager.selectRunById(intent.id)
            is HomeIntent.DeleteRun -> savedRunsManager.deleteRunById(intent.id)
        }
    }
}