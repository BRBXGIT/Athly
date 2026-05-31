package com.example.track.di

import com.example.common.logic.dispatchers.DispatcherQualifier
import com.example.common.logic.BaseMVIVM
import com.example.track.screen.HomeVM
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel


val homeModule = module {

    viewModel {
        HomeVM(
            runRepo = get(),
            savedRunsRepo = get(),
            dispatchedIo = get(qualifier = DispatcherQualifier.DispatcherIo),
        )
    } bind BaseMVIVM::class
}