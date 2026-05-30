package com.example.track.logic.track.manager

import com.example.domain.track.models.track.DomainPathPoint
import com.example.domain.track.models.track.DomainTrackState
import com.example.domain.track.repo.TrackRepo
import com.example.track.logic.track.models.TrackState
import com.example.track.logic.track.models.UiTrackState
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.maplibre.geojson.Point

internal class TrackManagerImpl(
    private val trackRepo: TrackRepo,
    private val scope: CoroutineScope,
) : TrackManager {

    private val _state = MutableStateFlow(TrackState())
    override val state = _state.asStateFlow()

    init {
        observeTrackState()
    }

    override fun startTraining() {
        trackRepo.startService()
    }

    override fun continueOrPauseTraining() {
        trackRepo.continueOrPauseService()
    }

    override fun stopTraining() {
        trackRepo.stopService()
    }

    override fun restartLocation() {
        trackRepo.restartLocation()
    }

    private fun observeTrackState() {
        scope.launch {
            trackRepo.domainTrack.collect { track ->
                _state.update { state ->
                    state.copy(
                        timeSeconds = track.timeSeconds,
                        distanceMeters = track.distanceMeters,
                        accuracy = track.accuracy.toDouble(),
                        trackState = track.trackState.toUiTrackState(),
                        pathPoints = track.pathPoints.map {
                            point -> point.toPoint()
                        }.toPersistentList(),
                    )
                }
            }
        }
    }

    // Mappers
    private fun DomainPathPoint.toPoint() =
        Point.fromLngLat(this.longitude, this.latitude)

    private fun DomainTrackState.toUiTrackState() =
        when (this) {
            DomainTrackState.TRACKING -> UiTrackState.TRACKING
            DomainTrackState.PAUSED -> UiTrackState.PAUSED
            DomainTrackState.STOPPED -> UiTrackState.STOPPED
        }
}