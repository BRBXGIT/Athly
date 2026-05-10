package com.example.track.home

sealed interface HomeIntent {
    data object StartTraining : HomeIntent
    data object ContinueOrPauseTraining : HomeIntent
    data object StopTraining : HomeIntent
    data object RestartLocation : HomeIntent

    data object ToggleLock : HomeIntent
}