package com.example.common.flow_utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn

context(viewModel: ViewModel)
fun <T> Flow<T>.stateInEagerly(initialState: T): StateFlow<T> {
    return this.stateIn(
        viewModel.viewModelScope,
        SharingStarted.Eagerly,
        initialState
    )
}

context(viewModel: ViewModel)
fun <T> Flow<T>.stateInLazily(initialState: T): StateFlow<T> {
    return this.stateIn(
        viewModel.viewModelScope,
        SharingStarted.Lazily,
        initialState
    )
}

context(viewModel: ViewModel)
fun <T> Flow<T>.stateInWhileSubscribed(initialState: T): StateFlow<T> {
    return this.stateIn(
        viewModel.viewModelScope,
        SharingStarted.WhileSubscribed(1),
        initialState
    )
}

context(viewModel: ViewModel)
fun <T> Flow<T>.shareInEagerly(replay: Int = 1): SharedFlow<T> {
    return this.shareIn(
        viewModel.viewModelScope,
        SharingStarted.Eagerly,
        replay,
    )
}

context(viewModel: ViewModel)
fun <T> Flow<T>.shareInLazily(replay: Int = 1): SharedFlow<T> {
    return this.shareIn(
        viewModel.viewModelScope,
        SharingStarted.Lazily,
        replay
    )
}

context(viewModel: ViewModel)
fun <T> Flow<T>.shareInWhileSubscribed(replay: Int = 1): SharedFlow<T> {
    return this.shareIn(
        viewModel.viewModelScope,
        SharingStarted.WhileSubscribed(1),
        replay
    )
}