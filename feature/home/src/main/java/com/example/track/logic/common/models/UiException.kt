package com.example.track.logic.common.models

interface UiException {

    data object GpsDisabled: UiException

    data object LowAccuracy : UiException

    data object RunNotFound : UiException
}