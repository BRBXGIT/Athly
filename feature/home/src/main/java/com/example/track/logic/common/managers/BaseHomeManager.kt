package com.example.track.logic.common.managers

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

internal abstract class BaseHomeManager<State>(
    initialState: State,
) {
    protected val _state = MutableStateFlow(initialState)
    open val state = _state.asStateFlow()
}