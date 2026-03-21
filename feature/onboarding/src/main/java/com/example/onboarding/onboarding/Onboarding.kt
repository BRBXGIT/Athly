package com.example.onboarding.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.design_system.theme.theme.mColors
import com.example.onboarding.components.BottomBar
import com.example.onboarding.components.OnboardingPage

@Composable
internal fun Onboarding(
    state: OnboardingState
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomBar(state.currentStep, state.totalSteps)
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(mColors.background)
                .padding(innerPadding)
        ) {
            OnboardingPage(1)
        }
    }
}