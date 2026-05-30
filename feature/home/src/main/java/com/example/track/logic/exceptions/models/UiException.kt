package com.example.track.logic.exceptions.models

interface UiException {

    data object GpsDisabled: UiException

    data object LowAccuracy : UiException
}