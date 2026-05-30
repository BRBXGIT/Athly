package com.example.track.logic.saved_runs.models

import androidx.compose.runtime.Immutable
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class SavedRunsState(
    val runs: ImmutableList<UiSavedRun> = persistentListOf(),
    val selectedRun: UiSavedRun? = null,
)
