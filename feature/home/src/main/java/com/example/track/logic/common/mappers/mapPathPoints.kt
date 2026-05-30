package com.example.track.logic.common.mappers

import com.example.domain.run.common.DomainPathPoint
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList
import org.maplibre.geojson.Point

fun List<DomainPathPoint>.toUiPathPoints(): ImmutableList<Point> =
        this
            .map { domainPoint -> Point.fromLngLat(domainPoint.longitude, domainPoint.latitude) }
            .toPersistentList()

fun ImmutableList<Point>.toDomainPathPoints(): List<DomainPathPoint> =
    this
        .map { uiPoint -> DomainPathPoint(uiPoint.latitude(), uiPoint.longitude()) }