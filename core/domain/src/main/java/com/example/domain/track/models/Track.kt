package com.example.domain.track.models

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList

val murmanskMockTrack = Track(
    timeSeconds = 1250L, // ~20 минут бега
    distanceMeters = 2450f, // 2.45 км
    trackState = TrackState.STOPPED,
    pathPoints = listOf(
        PathPoint(latitude = 68.9705, longitude = 33.0748), // Площадь Пять Углов
        PathPoint(latitude = 68.9715, longitude = 33.0720), // Улица Ленина
        PathPoint(latitude = 68.9730, longitude = 33.0690), // В сторону парка
        PathPoint(latitude = 68.9750, longitude = 33.0650), // Проспект Кирова
        PathPoint(latitude = 68.9770, longitude = 33.0610), // Ближе к морвокзалу
        PathPoint(latitude = 68.9790, longitude = 33.0590)  // Остановка у порта
    ).toImmutableList()
)

data class Track(
    val timeSeconds: Long = 0L,
    val distanceMeters: Float = 0f,
    val pathPoints: ImmutableList<PathPoint> = persistentListOf(),
    val trackState: TrackState = TrackState.STOPPED,
)