package com.example.onboarding.components

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.design_system.theme.theme.AthlyTheme
import com.example.design_system.theme.theme.mDimens
import com.example.design_system.theme.theme.mTypography
import com.example.onboarding.R

private val BottomBarHeight = 100.dp

@Composable
fun BottomBar(
    currentStep: Int,
    totalSteps: Int
) {
    val stepString = stringResource(R.string.step)
    val ofString = stringResource(R.string.of)
    val fullString = remember(currentStep) { "$stepString $currentStep $ofString $totalSteps" }

    BottomAppBar(
        modifier = Modifier.height(BottomBarHeight)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(mDimens.paddingMedium)
        ) {
            Text(
                text = fullString,
                style = mTypography.titleMedium
            )

            NextOrFinishButton {  }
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
                    currentStep = 1,
                    totalSteps = 9
                )
            },
            modifier = Modifier.fillMaxSize()
        ) { _ -> }
    }
}