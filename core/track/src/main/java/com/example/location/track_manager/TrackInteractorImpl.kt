package com.example.location.track_manager

import android.location.Location
import android.os.SystemClock
import com.example.location.common.DataLocationException
import com.example.location.common.DataTrackState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

internal class TrackInteractorImpl : TrackInteractor, TrackDataSource {

    private val _timeSeconds = MutableStateFlow(0L)
    override val timeSeconds = _timeSeconds.asStateFlow()

    private val _distanceMeters = MutableStateFlow(0f)
    override val distanceMeters = _distanceMeters.asStateFlow()

    private val _accuracy = MutableStateFlow(Float.MAX_VALUE)
    override val accuracy = _accuracy.asStateFlow()

    private val _pathPoints = MutableStateFlow<List<Location>>(emptyList())
    override val pathPoints = _pathPoints.asStateFlow()

    private val _dataTrackState = MutableStateFlow(DataTrackState.STOPPED)
    override val trackState = _dataTrackState.asStateFlow()

    private val _currentException = MutableStateFlow<DataLocationException?>(null)
    override val currentException = _currentException.asStateFlow()

    override suspend fun processLocation(location: Location) {
        val accuracy = location.accuracy
        _accuracy.value = accuracy
        if (accuracy > 20f) {
            _currentException.value = DataLocationException.LowAccuracy
            return
        }
        if (_currentException.value != null) {
            _currentException.value = null
        }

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

    override fun updateTrackingState(state: DataTrackState) {
        _dataTrackState.value = state
    }

    override fun reset() {
        _timeSeconds.value = 0L
        _distanceMeters.value = 0f
        _pathPoints.value = emptyList()
        _currentException.value = null
        _dataTrackState.value = DataTrackState.STOPPED
    }

    override suspend fun updateException(exception: DataLocationException) {
        _currentException.value = exception
    }

    override suspend fun tickTimer(onUpdate: () -> Unit) {
        var lastTickTime = SystemClock.elapsedRealtime()

        while (trackState.value == DataTrackState.TRACKING) {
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
}