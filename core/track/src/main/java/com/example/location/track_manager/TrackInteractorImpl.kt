package com.example.location.track_manager

import android.location.Location
import android.os.SystemClock
import android.util.Log
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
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

    private val _exceptions = Channel<LocationClient.Exception>(Channel.BUFFERED)
    override val exception = _exceptions.receiveAsFlow()

    override suspend fun tickTimer(onUpdate: () -> Unit) {
        var lastTickTime = SystemClock.elapsedRealtime()

        while (trackingState.value == TrackingState.TRACKING) {
            delay(1000L)
            val currentTime = SystemClock.elapsedRealtime()
            val timeDelta = currentTime - lastTickTime
            if (timeDelta >= 1000L) {
                val secondsToAdd = (timeDelta / 1000L)
                _timeSeconds.value += secondsToAdd
                lastTickTime += (secondsToAdd * 1000L)
                onUpdate()
            }
        }
    }

    override fun processLocaiton(location: Location) {
        if (location.accuracy > 20f) return

        val currentPoints = pathPoints.value
        if (currentPoints.isNotEmpty()) {
            val prevLocation = currentPoints.last()
            val distance = prevLocation.distanceTo(location)
            if (distance > 1.0) {
                _distanceMeters.value += distance
                _pathPoints.update { currentList -> currentList + location }
            }
        } else {
            _pathPoints.update { currentList -> currentList + location }
        }
    }

    override fun updateTrackingState(state: TrackingState) {
        _trackingState.value = state
    }

    override suspend fun emitException(exception: LocationClient.Exception) {
        _exceptions.send(exception)
    }

    override fun reset() {
        _timeSeconds.value = 0L
        _distanceMeters.value = 0f
        _pathPoints.value = emptyList()
        _trackingState.value = TrackingState.STOPPED
    }
}