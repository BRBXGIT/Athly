package com.example.domain.track.models

sealed interface DomainLocationException {

    data object GpsDisabled : DomainLocationException
}