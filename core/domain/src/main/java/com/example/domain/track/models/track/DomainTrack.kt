package com.example.domain.track.models.track

data class DomainTrack(
    val timeSeconds: Long = 0L,
    val distanceMeters: Float = 0f,
    val pathPoints: List<DomainPathPoint> = emptyList(),
    val accuracy: Float = Float.MAX_VALUE,
    val trackState: DomainTrackState = DomainTrackState.STOPPED,
)