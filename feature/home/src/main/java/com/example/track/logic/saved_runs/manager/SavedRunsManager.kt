package com.example.track.logic.saved_runs.manager

import com.example.track.logic.saved_runs.models.SavedRunsState
import com.example.track.logic.saved_runs.models.UiSavedRun
import kotlinx.coroutines.flow.StateFlow

internal interface SavedRunsManager {

    val state: StateFlow<SavedRunsState>

    fun selectRunById(id: Int?)
    fun dropSelectedRun()
    fun upsertRun(run: UiSavedRun)
    fun deleteRunById(id: Int)
}