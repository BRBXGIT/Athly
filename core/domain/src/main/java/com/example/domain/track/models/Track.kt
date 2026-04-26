package com.example.domain.track.models

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

data class Track(
    val timeSeconds: Long = 0L,
    val distanceMeters: Float = 0f,
    val pathPoints: ImmutableList<PathPoint> = persistentListOf(),
    val trackState: TrackState = TrackState.STOPPED,
)