package com.example.track.logic.common.managers.exceptions.manager

import com.example.domain.run.run.RunRepo
import com.example.domain.run.run.models.DomainLocationException
import com.example.track.logic.common.managers.BaseHomeManager
import com.example.track.logic.common.managers.exceptions.models.ExceptionsState
import com.example.track.logic.common.models.UiException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class ExceptionsManagerImpl(
    private val runRepo: RunRepo,
    private val scope: CoroutineScope,
) : BaseHomeManager<ExceptionsState>(ExceptionsState()),
    ExceptionsManager {

    init {
        observeExceptions()
    }

    override fun sendException(exception: UiException) {
        _state.update { it.sendException(exception) }
    }

    private fun observeExceptions() {
        scope.launch {
            runRepo.exceptions.collect { exception ->
                _state.update { it.sendException(exception.toUiException()) }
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