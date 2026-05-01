package com.example.domain.track.models

sealed interface TrackException {
    data object GPS : TrackException
    data object Network : TrackException
}