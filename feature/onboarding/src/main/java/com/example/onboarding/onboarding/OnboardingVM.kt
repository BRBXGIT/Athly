package com.example.onboarding.onboarding

import com.example.common.onboarding.BaseOnboardingVM
import com.example.common.utils.toLazily
import com.example.domain.onboarding.repo.OnboardingRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine

internal class OnboardingVM(
    onboardingRepo: OnboardingRepo
) : BaseOnboardingVM(onboardingRepo) {

    private val _state = MutableStateFlow(OnboardingState())
    val state = combine(
        flow = onboardingState,
        flow2 = _state
    ) { onboardingState, initial ->
        initial.copy(onboardingState = onboardingState)
    }.toLazily(OnboardingState())
}