package com.example.track.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.maplibre.compose.map.MapOptions
import org.maplibre.compose.map.MaplibreMap
import org.maplibre.compose.map.OrnamentOptions
import org.maplibre.compose.style.BaseStyle

@Composable
fun Map(
    modifier: Modifier = Modifier,
) {
    Box(modifier) {
        MaplibreMap(
            modifier = Modifier.align(Alignment.Center),
            baseStyle = BaseStyle.Uri("asset://map_styles/map_style_dark.json"),
            options = MapOptions(ornamentOptions = OrnamentOptions.AllDisabled),
        )
    }
}