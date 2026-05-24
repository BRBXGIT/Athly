package com.example.common.vm_utils

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emptyFlow

abstract class BaseMVIVM <State, Intent, Effect> : ViewModel() {

    abstract val state: StateFlow<State>

    open val effects: Flow<Effect> = emptyFlow()

    abstract fun onIntent(intent: Intent)

    open fun onEffect(effect: Effect) {}
}