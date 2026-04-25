package com.example.domain.onboarding.repo

import com.example.domain.onboarding.models.OnboardingState
import kotlinx.coroutines.flow.Flow

interface OnboardingRepo {

    val isOnboardingCompleted: Flow<OnboardingState>

    suspend fun saveOnboardingCompleted()
}