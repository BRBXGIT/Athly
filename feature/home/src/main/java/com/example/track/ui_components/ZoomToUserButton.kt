package com.example.track.ui_components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.theme.icons.AthlyIcons
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors

@Composable
internal fun ZoomToUserButton(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        enabled = enabled,
        modifier = modifier,
        contentColor = mColors.onSurfaceVariant,
        color = mColors.surfaceContainerHigh,
        shape = CircleShape,
        onClick = onClick
    ) {
        AthlyIcon(
            icon = AthlyIcons.Outlined.Gps,
            modifier = Modifier.padding(12.dp)
        )
    }
}


@Preview
@Composable
private fun ZoomToUserButtonPreview() {
    AthlyTheme {
        ZoomToUserButton(onClick = {}, enabled = true)
    }
}