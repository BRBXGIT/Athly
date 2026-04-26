package com.example.track.home

import androidx.compose.runtime.Immutable
import com.example.domain.track.models.Track

@Immutable
data class HomeState(
    val track: Track = Track(),
    val isControllerLocked: Boolean = true,
) {
    fun toggleLock() =
        copy(isControllerLocked = !isControllerLocked)
}