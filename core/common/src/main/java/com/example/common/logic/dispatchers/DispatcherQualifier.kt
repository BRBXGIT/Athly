package com.example.common.logic.dispatchers

import org.koin.core.qualifier.Qualifier
import org.koin.core.qualifier.QualifierValue

enum class DispatcherQualifier : Qualifier {
    DispatcherIo, DispatcherMain, DispatcherDefault;
    override val value: QualifierValue get() = this.name
}