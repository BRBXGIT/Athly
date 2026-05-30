package com.example.location.track_manager

import android.location.Location
import android.os.SystemClock
import com.example.location.common.DataLocationException
import com.example.location.common.DataTrackState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TrackInteractorImpl : TrackInteractor, TrackDataSource {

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

    private val _exceptions = MutableSharedFlow<DataLocationException?>()
    override val exceptions = _exceptions.asSharedFlow()

    override suspend fun processLocation(location: Location) {
        val accuracy = location.accuracy
        _accuracy.value = accuracy
        val currentException =
            exceptions.replayCache.lastOrNull()
        if (accuracy > 20f) {
            if (currentException != DataLocationException.LowAccuracy) {
                emitException(DataLocationException.LowAccuracy)
            }
            return
        }
        if (currentException != null) {
            _exceptions.emit(null)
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
        _dataTrackState.value = DataTrackState.STOPPED
    }

    override suspend fun emitException(exception: DataLocationException) {
        _exceptions.emit(exception)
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