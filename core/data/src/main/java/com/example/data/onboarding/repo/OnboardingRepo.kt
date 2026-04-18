package com.example.data.onboarding.repo

import com.example.data.onboarding.models.OnboardingState
import kotlinx.coroutines.flow.Flow

interface OnboardingRepo {

    val isOnboardingCompleted: Flow<OnboardingState>

    suspend fun saveOnboardingCompleted()
}