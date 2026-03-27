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
    state: OnboardingState,
    onIntent: (OnboardingIntent) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            val currentStep = state.currentStep.onboardingStepType.typeToIndex() + 1
            val totalSteps = state.steps.size
            BottomBar(currentStep, totalSteps, onIntent)
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(mColors.background)
                .padding(innerPadding)
        ) {
            val currentStep = state.currentStep
            OnboardingPage(currentStep, onIntent)
        }
    }
}