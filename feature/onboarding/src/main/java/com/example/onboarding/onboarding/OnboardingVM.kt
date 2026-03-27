package com.example.onboarding.onboarding

import androidx.lifecycle.ViewModel
import com.example.common.utils.toLazily
import com.example.domain.onboarding.repo.OnboardingRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

internal class OnboardingVM(
    private val onboardingRepo: OnboardingRepo
) : ViewModel() {
    private val _state = MutableStateFlow(OnboardingState())
    val state = _state.toLazily(OnboardingState())

    fun sendIntent(intent: OnboardingIntent) {
        when(intent) {
            OnboardingIntent.ChangeToNextPage ->
                _state.update { it.withNextPage() }
            OnboardingIntent.ChangeToPreviousPage ->
                _state.update { it.withPreviousPage() }

            is OnboardingIntent.UpdateIsEnabled ->
                _state.update { it.withStepEnabled(intent.stepType) }
        }
    }
}