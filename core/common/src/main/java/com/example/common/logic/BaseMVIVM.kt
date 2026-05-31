package com.example.common.logic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.common.shareInLazily
import com.example.common.common.stateInLazily
import com.example.common.ui.effects.CommonUiEffect
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

abstract class BaseMVIVM<State, in Intent, LocalUiEffect>(
    initialState: State,
) : ViewModel() {

    protected val _state = MutableStateFlow(initialState)
    open val state: StateFlow<State> = _state.stateInLazily(initialState)

    protected val _commonUiEfects = MutableSharedFlow<CommonUiEffect?>()
    open val commonUiEffects: SharedFlow<CommonUiEffect?> = _commonUiEfects.shareInLazily()

    protected val _localUiEffects = MutableSharedFlow<LocalUiEffect?>()
    open val localUiEffects: SharedFlow<LocalUiEffect?> = _localUiEffects.shareInLazily()

    open fun onIntent(intent: Intent) {}

    open fun onCommonUiEffect(effect: CommonUiEffect?) {
        viewModelScope.launch { _commonUiEfects.emit(effect) }
    }

    open fun onLocalUiEffect(effect: LocalUiEffect?) {
        viewModelScope.launch { _localUiEffects.emit(effect) }
    }
}