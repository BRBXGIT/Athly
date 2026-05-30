package com.example.track.logic.common.managers.exceptions.models

import androidx.compose.runtime.Immutable
import com.example.track.logic.common.models.UiException

@Immutable
data class ExceptionsState(
    val currentException: UiException? = null,
) {
    fun sendException(exception: UiException?) =
        copy(currentException = exception)
}