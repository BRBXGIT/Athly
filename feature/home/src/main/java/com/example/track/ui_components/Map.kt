package com.example.track.ui_components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.design_system.theme.theme.mColors
import kotlinx.collections.immutable.ImmutableList
import org.maplibre.compose.camera.CameraState
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.dsl.exponential
import org.maplibre.compose.expressions.dsl.interpolate
import org.maplibre.compose.expressions.dsl.zoom
import org.maplibre.compose.expressions.value.LineCap
import org.maplibre.compose.expressions.value.LineJoin
import org.maplibre.compose.layers.CircleLayer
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
internal fun Map(
    modifier: Modifier = Modifier,
    cameraState: CameraState,
    pathPoints: ImmutableList<Point>,
    accuracy: Double?,
) {
    Box(modifier) {
        MaplibreMap(
            cameraState = cameraState,
            modifier = Modifier.align(Alignment.Center),
            baseStyle = BaseStyle.Uri("asset://map_styles/map_style_dark.json"),
            options = MapOptions(ornamentOptions = OrnamentOptions.AllDisabled),
        ) {
            val routeGeoJson = rememberGeoJsonSource(
                data = GeoJsonData.JsonString(LineString.fromLngLats(pathPoints).toJson())
            )
            MapLine(routeGeoJson)

            if (pathPoints.isNotEmpty()) {
                val userGeoJson = rememberGeoJsonSource(
                    data = GeoJsonData.JsonString(pathPoints.last().toJson())
                )
                LocationPuck(
                    locationSource = userGeoJson,
                    accuracy = accuracy,
                    metersPerDp = cameraState.metersPerDpAtTarget,
                )
            }
        }
    }
}

@Composable
private fun MapLine(jsonSource: Source) {
    LineLayer(
        id = "route-line",
        source = jsonSource,
        color = const(mColors.secondary),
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

@Composable
private fun LocationPuck(
    locationSource: Source,
    accuracy: Double?,
    metersPerDp: Double,
) {
    accuracy?.let { acc ->
        val isLocationAccurate = acc <= 10.0f
        CircleLayer(
            id = "location-accuracy",
            visible = isLocationAccurate,
            source = locationSource,
            radius = const((acc / metersPerDp).dp),
            opacity = const(0.2f),
            color = const(mColors.primary),
            strokeColor = const(mColors.primary),
            strokeWidth = const(1.5.dp)
        )
    }

    CircleLayer(
        id = "location-puck-border",
        source = locationSource,
        radius = const(8.dp),
        strokeWidth = const(4.dp),
        strokeColor = const(mColors.primaryContainer),
        color = const(Color.Transparent)
    )

    CircleLayer(
        id = "location-puck",
        source = locationSource,
        radius = const(5.dp),
        color = const(mColors.primary)
    )
}