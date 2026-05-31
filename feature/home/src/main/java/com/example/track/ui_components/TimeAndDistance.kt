package com.example.track.ui_components

import com.example.home.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.common.common.formatters.formatDistanceKM
import com.example.common.common.formatters.formatTimeHMS
import com.example.design_system.containers.AthlyRollingContent
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mShapes
import com.example.design_system.theme.theme.mTypography

@Composable
internal fun TimeAndDistance(
    modifier: Modifier = Modifier,
    seconds: Long,
    meters: Float,
) {
    Surface(
        shape = mShapes.small,
        modifier = modifier,
        color = mColors.secondaryContainer,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(mDimens.paddingSmall)
        ) {
            val time = seconds.formatTimeHMS()
            val distance = meters.formatDistanceKM()
            val kmPostfix = stringResource(id = R.string.kilometers_postfix)
            val fullString = stringResource(
                id = R.string.time_distance_format,
                time,
                distance,
                kmPostfix
            )
            fullString.forEach { char ->
                AthlyRollingContent(
                    targetState = char,
                ) { animatedChar ->
                    Text(
                        text = animatedChar.toString(),
                        color = mColors.onSecondaryContainer,
                        style = mTypography.bodyLarge.copy(
                            fontFeatureSettings = "tnum"
                        ),
                        softWrap = false
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun TimeAndSecondsPreview() {
    AthlyTheme {
        TimeAndDistance(
            seconds = 100,
            meters = 1124.0f,
        )
    }
}