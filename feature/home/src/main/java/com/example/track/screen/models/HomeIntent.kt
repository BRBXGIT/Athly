package com.example.track.screen.models

interface HomeIntent {

    data object StartTraining : HomeIntent
    data object ContinueOrPauseTraining : HomeIntent
    data object StopTraining : HomeIntent
    data object RestartLocation : HomeIntent
    data object ToggleControllerLock : HomeIntent
}