package com.example.track.logic.saved_runs.models

import androidx.compose.runtime.Immutable
import com.example.track.logic.common.models.UiRun
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.maplibre.geojson.Point

@Immutable
data class UiSavedRun(
    override val timeSeconds: Long = 0L,
    override val distanceMeters: Float = 0f,
    override val pathPoints: ImmutableList<Point> = persistentListOf(),
    val id: Int? = null,
    val date: Long = 0L,
) : UiRun
