package com.example.location.track_manager

import android.location.Location
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update

class TrackInteractorImpl : TrackInteractor, TrackDataSource {

    private val _timeSeconds = MutableStateFlow(0L)
    override val timeSeconds = _timeSeconds.asStateFlow()

    private val _distanceMeters = MutableStateFlow(0f)
    override val distanceMeters = _distanceMeters.asStateFlow()

    private val _pathPoints = MutableStateFlow<List<Location>>(emptyList())
    override val pathPoints = _pathPoints.asStateFlow()

    private val _trackingState = MutableStateFlow(TrackingState.STOPPED)
    override val trackingState = _trackingState.asStateFlow()

    private val _locationExceptions = Channel<LocationClient.LocationException>(Channel.BUFFERED)
    override val exception = _locationExceptions.receiveAsFlow()

    override fun addSeconds(seconds: Long) {
        _timeSeconds.value += seconds
    }

    override fun updateDistance(meters: Float) {
        _distanceMeters.value += meters
    }

    override fun addPathPoint(point: Location) {
        _pathPoints.update { currentList -> currentList + point }
    }

    override fun updateTrackingState(state: TrackingState) {
        _trackingState.value = state
    }

    override suspend fun emitException(exception: LocationClient.LocationException) {
        _locationExceptions.send(exception)
    }

    override fun reset() {
        _timeSeconds.value = 0L
        _distanceMeters.value = 0f
        _pathPoints.value = emptyList()
        _trackingState.value = TrackingState.STOPPED
    }
}