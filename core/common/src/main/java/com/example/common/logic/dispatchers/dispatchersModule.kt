package com.example.common.logic.dispatchers

import kotlinx.coroutines.Dispatchers
import org.koin.dsl.module

val dispatchersModule = module {
    single(qualifier = DispatcherQualifier.DispatcherIo) {
        Dispatchers.IO
    }
    single(qualifier = DispatcherQualifier.DispatcherMain) {
        Dispatchers.Main
    }
    single(qualifier = DispatcherQualifier.DispatcherDefault) {
        Dispatchers.Default
    }
}