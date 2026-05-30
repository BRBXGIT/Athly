package com.example.domain.run.run.models

sealed interface DomainLocationException {

    data object GpsDisabled : DomainLocationException
    data object LowAccuracy : DomainLocationException
}