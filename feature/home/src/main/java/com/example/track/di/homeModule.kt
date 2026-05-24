package com.example.track.di

import com.example.common.vm_utils.BaseMVIVM
import com.example.track.screen.vm.HomeVM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val homeModule = module {

    viewModelOf(::HomeVM) bind BaseMVIVM::class
}