package com.example.domain.track.models

sealed interface TrackException {

    data object GpsDisabled : TrackException
}