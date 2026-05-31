package com.example.onboarding.ui_components

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.design_system.components.icons.AthlyIcon
import com.example.design_system.containers.AthlyRollingContent
import com.example.design_system.theme.icons.AthlyIcons
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mColors
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mShapes
import com.example.design_system.theme.theme.mTypography
import com.example.onboarding.R
import com.example.onboarding.onboarding.OnboardingIntent

@Composable
internal fun BottomBar(
    modifier: Modifier = Modifier,
    currentIndex: Int,
    totalSteps: Int,
    onIntent: (OnboardingIntent) -> Unit
) {
    BottomAppBar(modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(mDimens.paddingMedium),
        ) {
            AthlyRollingContent(targetState = currentIndex) { animatedIndex ->
                Text(
                    text = stringResource(R.string.step_of, animatedIndex + 1, totalSteps),
                    style = mTypography.titleMedium,
                )
            }

            val finish = currentIndex == totalSteps - 1
            NextOrFinishButton(
                onClick = {
                    if (finish) {
                        onIntent(OnboardingIntent.Finish)
                    } else {
                        onIntent(OnboardingIntent.ChangeToNextPage)
                    }
                },
                finish = finish,
            )
        }
    }
}

@Composable
private fun NextOrFinishButton(
    onClick: () -> Unit,
    finish: Boolean = false
) {
    Button(
        modifier = Modifier.fillMaxHeight(),
        shape = mShapes.large,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = mColors.secondary,
            contentColor = mColors.onSecondary
        ),
    ) {
        AthlyRollingContent(
            targetState = finish
        ) { finish ->
            AthlyIcon(
                icon = if (finish) AthlyIcons.Filled.DoubleCheck else AthlyIcons.Filled.ArrowRight,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview
@Composable
private fun BottomBarPreview() {
    AthlyTheme {
        Scaffold(
            bottomBar = {
                BottomBar(
                    modifier = Modifier.height(100.dp),
                    currentIndex = 1,
                    totalSteps = 5,
                    onIntent = {},
                )
            },
            modifier = Modifier.fillMaxSize()
        ) { _ -> }
    }
}