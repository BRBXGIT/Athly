package com.example.athly.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import com.example.athly.di.appStartingModule
import com.example.common.dispatchers.dispatchersModule
import com.example.common.notifications.notificationManagerModule
import com.example.data.di.repoModule
import com.example.local.di.data_store.dataStoreModule
import com.example.local.di.prefs_manager.prefsManagerModule
import com.example.location.di.locationClientModule
import com.example.location.di.trackInteractorModule
import com.example.location.track_service.TrackService
import com.example.onboarding.di.onboardingModule
import com.example.track.di.homeModule
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

internal class AthlyApp : Application() {

    private val notificationManager: NotificationManager by inject()

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@AthlyApp)
            modules(
                // Local
                dataStoreModule,
                prefsManagerModule,
                // Location
                locationClientModule,
                trackInteractorModule,
                // Common
                dispatchersModule,
                notificationManagerModule,
                // Repo
                repoModule,
                // Features
                onboardingModule,
                homeModule,
                // App
                appStartingModule
            )
        }

        val channel = NotificationChannel(
            TrackService.NOTIFICATION_CHANNEL_ID,
            TrackService.NOTIFICATION_CHANNEL_NAME,
            NotificationManager.IMPORTANCE_HIGH
        )
        notificationManager.createNotificationChannel(channel)
    }
}