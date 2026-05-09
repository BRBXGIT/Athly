package com.example.track.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.design_system.theme.theme.mColors
import com.example.domain.track.models.PathPoint
import kotlinx.collections.immutable.ImmutableList
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.dsl.exponential
import org.maplibre.compose.expressions.dsl.interpolate
import org.maplibre.compose.expressions.dsl.zoom
import org.maplibre.compose.expressions.value.LineCap
import org.maplibre.compose.expressions.value.LineJoin
import org.maplibre.compose.layers.LineLayer
import org.maplibre.compose.map.MapOptions
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.OrnamentOptions
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.Source
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.style.BaseStyle
import org.maplibre.geojson.LineString
import org.maplibre.geojson.Point

@Composable
fun Map(
    modifier: Modifier = Modifier,
    points: ImmutableList<PathPoint>,
) {
    val routePoints = remember(points) {
        points.map { pathPoint ->
            Point.fromLngLat(pathPoint.longitude, pathPoint.latitude)
        }
    }

    Box(modifier) {
        MaplibreMap(
            modifier = Modifier.align(Alignment.Center),
            baseStyle = BaseStyle.Uri("asset://map_styles/map_style_dark.json"),
            options = MapOptions(ornamentOptions = OrnamentOptions.AllDisabled),
        ) {
            val routeGeoJson = rememberGeoJsonSource(
                GeoJsonData.JsonString(LineString.fromLngLats(routePoints).toJson())
            )
            MapLine(routeGeoJson)
        }
    }
}

@Composable
private fun MapLine(
    jsonSource: Source,
) {
    LineLayer(
        id = "route-line",
        source = jsonSource,
        color = const(mColors.primary),
        cap = const(LineCap.Round),
        join = const(LineJoin.Round),
        width = interpolate(
            type = exponential(1.5f),
            input = zoom(),
            5f to const(0.5.dp),
            12f to const(2.dp),
            15f to const(5.dp),
            20f to const(15.dp)
        ),
        dasharray = const(listOf(0.01f, 4f))
    )
}