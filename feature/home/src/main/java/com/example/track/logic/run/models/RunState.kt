package com.example.track.logic.run.models

import androidx.compose.runtime.Immutable
import com.example.track.logic.common.models.UiRun
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.maplibre.geojson.Point

val murmanskRoute = persistentListOf(
    // Внимание: сначала Longitude (33.0...), потом Latitude (68.9...)
    Point.fromLngLat(33.074542, 68.969569), // Старт: Площадь Пять Углов
    Point.fromLngLat(33.075838, 68.971215), // Проспект Ленина, движение на север
    Point.fromLngLat(33.077063, 68.973163), // Пересечение с ул. Володарского
    Point.fromLngLat(33.078229, 68.974955), // Сквер у памятника Ленину
    Point.fromLngLat(33.079201, 68.976532), // Пересечение с ул. Карла Маркса
    Point.fromLngLat(33.080133, 68.977821), // Памятник Анатолию Бредову
    Point.fromLngLat(33.081512, 68.979667)  // Финиш: Краеведческий музей
)

@Immutable
data class RunState(
    override val timeSeconds: Long = 0L,
    override val distanceMeters: Float = 0f,
    override val pathPoints: ImmutableList<Point> = persistentListOf(),
    val accuracy: Double = Double.MAX_VALUE,
    val trackState: UiRunState = UiRunState.STOPPED,
) : UiRun