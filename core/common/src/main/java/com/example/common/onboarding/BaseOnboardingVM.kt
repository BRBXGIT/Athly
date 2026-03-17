package com.example.common.onboarding

import androidx.lifecycle.ViewModel
import com.example.domain.onboarding.repo.OnboardingRepo

abstract class BaseOnboardingVM(
    private val onboardingRepo: OnboardingRepo
) : ViewModel() {

    protected val onboardingState = onboardingRepo.isOnboardingCompleted
}