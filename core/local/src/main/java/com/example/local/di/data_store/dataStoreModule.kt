package com.example.local.di.data_store

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

private const val ONBOARDING_DATASTORE_NAME = "athly_onboarding_prefs"

private val Context.onboardingStore by preferencesDataStore(ONBOARDING_DATASTORE_NAME)

val dataStoreModule = module {
    single(qualifier = DataStoreQualifier.Onboarding) {
        androidContext().onboardingStore
    }
}