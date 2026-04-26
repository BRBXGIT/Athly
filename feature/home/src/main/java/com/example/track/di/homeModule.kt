package com.example.track.di

import com.example.common.dispatchers.DispatcherQualifier
import com.example.track.home.HomeVM
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel

val homeModule = module {
    viewModel {
        HomeVM(
            trackRepo = get(),
            dispatcherIo = get(qualifier = DispatcherQualifier.DispatcherIo)
        )
    }
}