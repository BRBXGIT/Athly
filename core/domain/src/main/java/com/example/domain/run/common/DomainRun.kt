package com.example.domain.run.common

interface DomainRun {

    val timeSeconds: Long
    val distanceMeters: Float
    val pathPoints: List<DomainPathPoint>
}