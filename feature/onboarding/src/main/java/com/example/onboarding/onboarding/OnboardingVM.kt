package com.example.onboarding.onboarding

import androidx.lifecycle.ViewModel
import com.example.common.utils.toLazily
import com.example.domain.onboarding.repo.OnboardingRepo
import kotlinx.coroutines.flow.MutableStateFlow

internal class OnboardingVM(
    private val onboardingRepo: OnboardingRepo
) : ViewModel() {
    private val _state = MutableStateFlow(OnboardingState())
    val state = _state.toLazily(OnboardingState())
}