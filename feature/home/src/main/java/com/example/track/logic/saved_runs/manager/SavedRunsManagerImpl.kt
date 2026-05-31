package com.example.track.logic.saved_runs.manager

import androidx.compose.material3.SnackbarDuration
import com.example.common.ui.effects.CommonUiEffect
import com.example.common.ui.snackbars.SnackbarEffect
import com.example.common.ui.snackbars.SnackbarSeverity
import com.example.domain.run.saved.SavedRunsRepo
import com.example.domain.run.saved.models.DomainSavedRun
import com.example.home.R
import com.example.track.logic.common.BaseHomeManager
import com.example.track.logic.common.mappers.toDomainPathPoints
import com.example.track.logic.common.mappers.toUiPathPoints
import com.example.track.logic.saved_runs.models.SavedRunsState
import com.example.track.logic.saved_runs.models.UiSavedRun
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class SavedRunsManagerImpl(
    private val savedRunsRepo: SavedRunsRepo,
    private val scope: CoroutineScope,
    private val dispatcherIo: CoroutineDispatcher,
    private val onCommonUiEffect: (CommonUiEffect?) -> Unit,
) : BaseHomeManager<SavedRunsState>(SavedRunsState()),
    SavedRunsManager {

    init {
        observeRuns()
    }

    override fun selectRunById(id: Int?) {
        scope.launch(dispatcherIo) {
            val run = savedRunsRepo.getRunById(id)
            run?.let {
                _state.update { state ->
                    state.copy(
                        selectedRun = run.toUiSavedRun()
                    )
                }
            } ?: onCommonUiEffect(
                CommonUiEffect.ShowSnackbar(
                    SnackbarEffect(
                        messageRes = R.string.run_not_found,
                        severity = SnackbarSeverity.Warning,
                        duration = SnackbarDuration.Short,
                    )
                )
            )
        }
    }

    override fun dropSelectedRun() {
        _state.update { it.copy(selectedRun = null) }
    }

    override fun upsertRun(run: UiSavedRun) {
        scope.launch(dispatcherIo) {
            savedRunsRepo.upsertRun(run.toDomainSavedRun())
        }
    }

    override fun deleteRunById(id: Int) {
        scope.launch(dispatcherIo) {
            savedRunsRepo.deleteRunById(id)
        }
    }

    private fun observeRuns() {
        scope.launch {
            savedRunsRepo.getRuns().collect { domainRuns ->
                _state.update { state ->
                    state.copy(
                        runs = domainRuns.toUiSavedRun(),
                    )
                }
            }
        }
    }

    // --- Mappers ---
    private fun List<DomainSavedRun>.toUiSavedRun(): ImmutableList<UiSavedRun> =
        this.map { domainRun -> domainRun.toUiSavedRun() }.toPersistentList()

    private fun DomainSavedRun.toUiSavedRun(): UiSavedRun =
        UiSavedRun(
            timeSeconds = this.timeSeconds,
            distanceMeters = this.distanceMeters,
            pathPoints = this.pathPoints.toUiPathPoints(),
            id = this.id,
            date = this.date,
        )

    private fun UiSavedRun.toDomainSavedRun(): DomainSavedRun =
        DomainSavedRun(
            timeSeconds = this.timeSeconds,
            distanceMeters = this.distanceMeters,
            pathPoints = this.pathPoints.toDomainPathPoints(),
            id = this.id,
            date = this.date,
        )
}