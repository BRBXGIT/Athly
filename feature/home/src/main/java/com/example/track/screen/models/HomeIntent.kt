package com.example.track.screen.models

interface HomeIntent {

    // Run
    data object StartTraining : HomeIntent
    data object ContinueOrPauseTraining : HomeIntent
    data object StopTraining : HomeIntent
    data object RestartLocation : HomeIntent

    // Controller
    data object ToggleControllerLock : HomeIntent

    // Saved runs
    data object AddRun : HomeIntent
    data object DropSelected : HomeIntent
    @JvmInline
    value class SelectRun(val id: Int?) : HomeIntent
    @JvmInline
    value class DeleteRun(val id: Int) : HomeIntent
}