package com.example.domain.run.run.models

import com.example.domain.run.common.DomainPathPoint
import com.example.domain.run.common.DomainRun

data class DomainRun(
    override val timeSeconds: Long = 0L,
    override val distanceMeters: Float = 0f,
    override val pathPoints: List<DomainPathPoint> = emptyList(),
    val accuracy: Float = Float.MAX_VALUE,
    val trackState: DomainRunState = DomainRunState.STOPPED,
) : DomainRun