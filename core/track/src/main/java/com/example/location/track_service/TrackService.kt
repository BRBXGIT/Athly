package com.example.location.track_service

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.location.Location
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.common.dispatchers.DispatcherQualifier
import com.example.location.R
import com.example.location.common.TrackingState
import com.example.location.location_client.LocationClient
import com.example.location.track_manager.TrackInteractor
import com.example.location.track_manager.TrackDataSource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class TrackService : Service(), KoinComponent {

    private val locationClient: LocationClient by inject()
    private val dispatcherIo: CoroutineDispatcher by inject(DispatcherQualifier.DispatcherIo)
    private val notificationManager: NotificationManager by inject()
    private val trackInteractor: TrackInteractor by inject()
    private val trackDataSource: TrackDataSource by inject()

    private val locationScope: CoroutineScope = CoroutineScope(SupervisorJob() + dispatcherIo)

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startLocationService()
            ACTION_STOP -> stopLocationService()
            ACTION_PAUSE -> pauseLocationService()
        }
        return super.onStartCommand(intent, flags, startId)
    }

    private fun startLocationService() {
        if (trackDataSource.trackingState.value == TrackingState.TRACKING) return

        val isFirstStart = trackDataSource.trackingState.value == TrackingState.STOPPED
        trackInteractor.updateTrackingState(TrackingState.TRACKING)

        if (isFirstStart) {
            startTimer()
            observeLocation()
            startForeground(FOREGROUND_ID, buildNotification())
        }
    }

    private fun startTimer() {
        locationScope.launch {
            while (true) {
                delay(1000L)
                if (trackDataSource.trackingState.value == TrackingState.TRACKING) {
                    trackInteractor.addSeconds(1)
                    updateNotification()
                }
            }
        }
    }

    private fun observeLocation() {
        locationClient
            .getLocationUpdates(2000L)
            .catch { e -> e.printStackTrace() }
            .onEach { location ->
                if (trackDataSource.trackingState.value == TrackingState.TRACKING) {
                    handleLocationUpdate(location)
                }
            }
            .launchIn(locationScope)
    }

    private fun handleLocationUpdate(location: Location) {
        val currentPoints = trackDataSource.pathPoints.value.toMutableList()
        if (currentPoints.isNotEmpty()) {
            val prevLocation = currentPoints.last()
            val distance = prevLocation.distanceTo(location)
            if (location.accuracy < 20 && distance > 1.0) {
                trackInteractor.updateDistance(distance)
                trackInteractor.addPathPoint(location)
            }
        } else {
            trackInteractor.addPathPoint(location)
        }
    }

    private fun updateNotification() {
        notificationManager.notify(FOREGROUND_ID, buildNotification())
    }

    private fun buildNotification(): Notification {
        val timeFormatted = formatTime(trackDataSource.timeSeconds.value)
        val distanceKm = "%.2f".format(trackDataSource.distanceMeters.value / 1000)

        val contentText = getString(
            R.string.tracking_notification_content,
            timeFormatted,
            distanceKm
        )

        val activityIntent = Intent(
            /* packageContext = */ this,
            /* cls = */ Class.forName("com.example.athly.app.MainActivity")
        ).apply {
            action = Intent.ACTION_MAIN
            addCategory(Intent.CATEGORY_LAUNCHER)
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            /* context = */ this,
            /* requestCode = */ 0,
            /* intent = */ activityIntent,
            /* flags = */ PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        return NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
            .setContentTitle(getString(R.string.tracking_notification_title))
            .setContentText(contentText)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setContentIntent(pendingIntent)
            .build()
    }

    private fun pauseLocationService() {
        if (trackDataSource.trackingState.value == TrackingState.TRACKING) {
            trackInteractor.updateTrackingState(TrackingState.PAUSED)
        } else if (trackDataSource.trackingState.value == TrackingState.PAUSED) {
            trackInteractor.updateTrackingState(TrackingState.TRACKING)
        }
        updateNotification()
    }

    private fun stopLocationService() {
        trackInteractor.reset()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun formatTime(seconds: Long): String {
        val h = seconds / 3600
        val m = (seconds % 3600) / 60
        val s = seconds % 60
        return if (h > 0) "%02d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
    }

    override fun onDestroy() {
        super.onDestroy()
        locationScope.cancel()
    }

    companion object {
        const val ACTION_START = "ACTION_START"
        const val ACTION_STOP = "ACTION_STOP"
        const val ACTION_PAUSE = "ACTION_PAUSE"
        const val NOTIFICATION_CHANNEL_ID = "TRACKING_NOTIFICATION_CHANNEL_ID"
        const val NOTIFICATION_CHANNEL_NAME = "TRACKING_NOTIFICATION_CHANNEL_NAME"
        private const val FOREGROUND_ID = 1
    }
}