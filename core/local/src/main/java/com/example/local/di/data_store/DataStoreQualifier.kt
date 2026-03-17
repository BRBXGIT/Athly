package com.example.local.di.data_store

import org.koin.core.qualifier.Qualifier
import org.koin.core.qualifier.QualifierValue

enum class DataStoreQualifier : Qualifier {
    Onboarding;
    override val value: QualifierValue get() = this.name
}