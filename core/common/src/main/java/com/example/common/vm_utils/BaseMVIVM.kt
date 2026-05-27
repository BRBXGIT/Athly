package com.example.common.vm_utils

import androidx.lifecycle.ViewModel
import com.example.common.flow_utils.shareInLazily
import com.example.common.flow_utils.stateInLazily
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

abstract class BaseMVIVM<State, in Intent, Effect>(
    initialState: State,
) : ViewModel() {

    protected val _state = MutableStateFlow(initialState)
    open val state: StateFlow<State> = _state.stateInLazily(initialState)

    protected val _effects = MutableSharedFlow<Effect>()
    open val effects: SharedFlow<Effect> = _effects.shareInLazily()

    abstract fun onIntent(intent: Intent)

    open fun onEffect(effect: Effect) {}
}