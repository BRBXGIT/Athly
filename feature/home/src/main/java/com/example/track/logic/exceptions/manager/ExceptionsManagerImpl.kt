package com.example.track.logic.exceptions.manager

import com.example.domain.track.models.DomainLocationException
import com.example.domain.track.repo.TrackRepo
import com.example.track.logic.exceptions.models.ExceptionsState
import com.example.track.logic.exceptions.models.UiException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class ExceptionsManagerImpl(
    private val trackRepo: TrackRepo,
    private val scope: CoroutineScope,
) : ExceptionsManager {

    private val _exceptionsState = MutableStateFlow(ExceptionsState())
    override val exceptionsState = _exceptionsState.asStateFlow()

    init {
        observeExceptions()
    }

    private fun observeExceptions() {
        scope.launch {
            trackRepo.exceptions.collect { exception ->
                _exceptionsState.update { state ->
                    state.copy(
                        currentException = exception.toUiException(),
                    )
                }
            }
        }
    }

    private fun DomainLocationException?.toUiException(): UiException? {
        return when (this) {
            DomainLocationException.GpsDisabled -> UiException.GpsDisabled
            DomainLocationException.LowAccuracy -> UiException.LowAccuracy
            null -> null
        }
    }
}