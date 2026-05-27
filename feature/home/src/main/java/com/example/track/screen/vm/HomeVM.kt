package com.example.track.screen.vm

import androidx.lifecycle.viewModelScope
import com.example.common.flow_utils.shareInLazily
import com.example.common.flow_utils.stateInLazily
import com.example.common.vm_utils.BaseMVIVM
import com.example.domain.track.models.DomainLocationException
import com.example.domain.track.repo.TrackRepo
import com.example.track.logic.controller.manager.ControllerManager
import com.example.track.logic.controller.manager.ControllerManagerImpl
import com.example.track.logic.track.manager.TrackManager
import com.example.track.logic.track.manager.TrackManagerImpl
import com.example.track.screen.models.HomeIntent
import com.example.track.screen.models.HomeState
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.combine

class HomeVM(private val trackRepo: TrackRepo) : BaseMVIVM<HomeState, HomeIntent, Unit>(
    initialState = HomeState(),
) {
    private val controllerManager: ControllerManager = ControllerManagerImpl()
    private val trackManager: TrackManager = TrackManagerImpl(trackRepo, viewModelScope)

    override val state get() = combine(
        flow = trackManager.state,
        flow2 = controllerManager.state,
    ) { trackState, controllerState ->
        HomeState(
            trackState = trackState,
            controllerState = controllerState,
        )
    }.stateInLazily(HomeState())

    val locationExceptions: SharedFlow<DomainLocationException?>
        get() = trackRepo.exceptions.shareInLazily()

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