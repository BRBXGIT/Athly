package com.example.onboarding.onboarding

import androidx.lifecycle.viewModelScope
import com.example.common.flow_utils.shareInLazily
import com.example.common.flow_utils.stateInLazily
import com.example.common.ui_utils.UiEffect
import com.example.common.vm_utils.BaseMVIVM
import com.example.domain.onboarding.repo.OnboardingRepo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class OnboardingVM(
    private val onboardingRepo: OnboardingRepo,
    private val dispatcherIo: CoroutineDispatcher
) : BaseMVIVM<OnboardingState, OnboardingIntent, UiEffect>() {
    private val _state = MutableStateFlow(OnboardingState())
    override val state = _state.stateInLazily(OnboardingState())

    private val _effects = MutableSharedFlow<UiEffect>()
    override val effects = _effects.shareInLazily()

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

    override fun onEffect(effect: UiEffect) {
        viewModelScope.launch { _effects.emit(effect) }
    }

    private fun setOnboardingCompleted() {
        viewModelScope.launch(dispatcherIo) {
            onboardingRepo.saveOnboardingCompleted()
        }
    }
}