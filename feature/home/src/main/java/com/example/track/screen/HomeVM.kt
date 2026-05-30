package com.example.track.screen

import androidx.lifecycle.viewModelScope
import com.example.common.flow_utils.stateInLazily
import com.example.common.vm_utils.BaseMVIVM
import com.example.domain.track.repo.TrackRepo
import com.example.track.logic.controller.manager.ControllerManager
import com.example.track.logic.controller.manager.ControllerManagerImpl
import com.example.track.logic.exceptions.manager.ExceptionsManager
import com.example.track.logic.exceptions.manager.ExceptionsManagerImpl
import com.example.track.logic.track.manager.TrackManager
import com.example.track.logic.track.manager.TrackManagerImpl
import com.example.track.screen.models.HomeIntent
import com.example.track.screen.models.HomeState
import kotlinx.coroutines.flow.combine

internal class HomeVM(trackRepo: TrackRepo) : BaseMVIVM<HomeState, HomeIntent, Unit>(
    initialState = HomeState(),
) {
    private val controllerManager: ControllerManager = ControllerManagerImpl()
    private val trackManager: TrackManager = TrackManagerImpl(trackRepo, viewModelScope)
    private val exceptionsManager: ExceptionsManager = ExceptionsManagerImpl(trackRepo, viewModelScope)

    override val state = combine(
        flow = trackManager.state,
        flow2 = controllerManager.state,
        flow3 = exceptionsManager.exceptionsState,
    ) { trackState, controllerState, exceptionsState ->
        HomeState(
            trackState = trackState,
            controllerState = controllerState,
            exceptionState = exceptionsState,
        )
    }.stateInLazily(HomeState())

    override fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.ContinueOrPauseTraining -> trackManager.continueOrPauseTraining()
            HomeIntent.StopTraining -> trackManager.stopTraining()
            HomeIntent.RestartLocation -> trackManager.restartLocation()
            HomeIntent.ToggleControllerLock -> controllerManager.toggleControllerLock()
            HomeIntent.StartTraining -> {
                trackManager.startTraining()
                controllerManager.toggleControllerLock()
            }
        }
    }
}