package com.example.location.di

import com.example.location.location_client.LocationClient
import com.example.location.location_client.LocationClientImpl
import com.google.android.gms.location.LocationServices
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val locationClientModule = module {
    single {
        LocationServices.getFusedLocationProviderClient(androidContext())
    }

    single<LocationClient> {
        LocationClientImpl(
            context = androidContext(),
            client = get(),
            trackInteractor = get(),
        )
    }
}