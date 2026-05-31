package com.example.track.screen

import androidx.lifecycle.viewModelScope
import com.example.common.common.stateInLazily
import com.example.common.logic.BaseMVIVM
import com.example.domain.run.run.RunRepo
import com.example.domain.run.saved.SavedRunsRepo
import com.example.track.logic.common.models.HomeUiEffect
import com.example.track.logic.controller.manager.ControllerHomeManagerImpl
import com.example.track.logic.controller.manager.ControllerManager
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
) : BaseMVIVM<HomeState, HomeIntent, HomeUiEffect>(
    initialState = HomeState(),
) {
    private val controllerManager: ControllerManager = ControllerHomeManagerImpl()
    private val runManager: RunManager = RunManagerImpl(
        runRepo = runRepo,
        scope = viewModelScope,
        onCommonUiEffect = ::onCommonUiEffect,
        onLocalUiEffect = ::onLocalUiEffect
    )
    private val savedRunsManager: SavedRunsManager = SavedRunsManagerImpl(
        savedRunsRepo = savedRunsRepo,
        scope = viewModelScope,
        dispatcherIo = dispatchedIo,
        onCommonUiEffect = ::onCommonUiEffect
    )

    override val state = combine(
        flow = runManager.state,
        flow2 = controllerManager.state,
        flow3 = savedRunsManager.state,
    ) { trackState, controllerState, savedRunsState ->
        HomeState(
            runState = trackState,
            controllerState = controllerState,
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
                savedRunsManager.dropSelectedRun()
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