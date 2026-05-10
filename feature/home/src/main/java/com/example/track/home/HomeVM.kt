package com.example.track.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.utils.toLazily
import com.example.domain.track.models.TrackException
import com.example.domain.track.repo.TrackRepo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeVM(
    private val trackRepo: TrackRepo,
    private val dispatcherIo: CoroutineDispatcher,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state = _state.toLazily(HomeState())

    val locationExceptions: Flow<TrackException> = trackRepo.exceptions

    init {
        observeTrackState()
    }

    fun sendIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.ContinueOrPauseTraining -> trackRepo.pauseService()
            HomeIntent.StartTraining -> trackRepo.startService()
            HomeIntent.RestartLocation -> trackRepo.restartLocation()
            HomeIntent.StopTraining -> stopTraining()

            HomeIntent.ToggleLock -> _state.update { it.toggleLock() }
        }
    }

    private fun stopTraining() {
        trackRepo.stopService()
        _state.update { it.toggleLock() }
    }

    private fun observeTrackState() {
        viewModelScope.launch {
            trackRepo.track.collect { track ->
                _state.update { it.copy(track = track) }
            }
        }
    }
}