package com.example.domain.track.models

sealed interface TrackException {

    data object AllDisabled : TrackException
    data object GpsDisabled : TrackException
    data object NetworkDisabled : TrackException
}