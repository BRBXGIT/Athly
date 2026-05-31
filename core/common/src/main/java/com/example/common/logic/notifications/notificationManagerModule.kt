package com.example.common.logic.notifications

import android.app.NotificationManager
import android.content.Context.NOTIFICATION_SERVICE
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val notificationManagerModule = module {
    single {
        androidContext().getSystemService(NOTIFICATION_SERVICE) as NotificationManager
    }
}