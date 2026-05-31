package com.example.onboarding.onboarding

import androidx.lifecycle.viewModelScope
import com.example.common.ui.effects.CommonUiEffect
import com.example.common.logic.BaseMVIVM
import com.example.domain.onboarding.OnboardingRepo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class OnboardingVM(
    private val onboardingRepo: OnboardingRepo,
    private val dispatcherIo: CoroutineDispatcher
) : BaseMVIVM<OnboardingState, OnboardingIntent, Unit>(
    initialState = OnboardingState(),
) {
    override fun onIntent(intent: OnboardingIntent) {
        when (intent) {
            OnboardingIntent.ChangeToNextPage -> {
                _state.update { currentState ->
                    val nextIndex = (currentState.currentIndex + 1).coerceAtMost(currentState.steps.lastIndex)
                    currentState.copy(currentIndex = nextIndex)
                }
            }
            OnboardingIntent.ChangeToPreviousPage -> {
                _state.update { currentState ->
                    val prevIndex = (currentState.currentIndex - 1).coerceAtLeast(0)
                    currentState.copy(currentIndex = prevIndex)
                }
            }
            is OnboardingIntent.SetPage -> {
                _state.update { currentState ->
                    currentState.copy(currentIndex = intent.index.coerceIn(0, currentState.steps.lastIndex))
                }
            }
            OnboardingIntent.Finish -> setOnboardingCompleted()
        }
    }

    private fun setOnboardingCompleted() {
        viewModelScope.launch(dispatcherIo) {
            onboardingRepo.saveOnboardingCompleted()
        }
    }
}