package com.example.location.common

import android.location.Location

data class DataTrack(
    val timeSeconds: Long,
    val distanceMeters: Float,
    val accuracy: Float,
    val pathPoints: List<Location>,
    val trackState: DataTrackState,
)
