package com.example.domain.run.saved.models

import com.example.domain.run.common.DomainPathPoint
import com.example.domain.run.common.DomainRun

data class DomainSavedRun(
    override val timeSeconds: Long = 0L,
    override val distanceMeters: Float = 0f,
    override val pathPoints: List<DomainPathPoint> = emptyList(),
    val id: Int? = null,
    val date: Long = 0L,
) : DomainRun
