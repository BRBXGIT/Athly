package com.example.track.logic.common.models

sealed interface HomeUiEffect {

    data object ShowGpsDialog : HomeUiEffect
}