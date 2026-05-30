package com.example.track.logic.run.models

import androidx.compose.runtime.Immutable

@Immutable
enum class UiRunState {
    TRACKING, PAUSED, STOPPED,
}