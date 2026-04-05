package com.example.onboarding.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.ui_helpers.effects.UiEffect
import com.example.common.utils.toLazily
import com.example.domain.onboarding.repo.OnboardingRepo
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

internal class OnboardingVM(
    private val onboardingRepo: OnboardingRepo,
    private val dispatcherIo: CoroutineDispatcher
) : ViewModel() {
    private val _state = MutableStateFlow(OnboardingState())
    val state = _state.toLazily(OnboardingState())

    private val _effects = Channel<UiEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun sendIntent(intent: OnboardingIntent) {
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

    fun sendEffect(effect: UiEffect) {
        viewModelScope.launch { _effects.send(effect) }
    }

    private fun setOnboardingCompleted() {
        viewModelScope.launch(dispatcherIo) {
            onboardingRepo.saveOnboardingCompleted()
        }
    }
}