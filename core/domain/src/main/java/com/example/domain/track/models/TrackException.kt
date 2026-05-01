package com.example.domain.track.models

sealed interface TrackException {
    data object GPS : TrackException
    data class Network(val message: String) : TrackException
}