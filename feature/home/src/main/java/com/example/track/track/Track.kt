@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.track.track

import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.design_system.theme.theme.mColors
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Track() {
    val context = LocalContext.current
    // Состояние включен ли GPS
    var isGpsEnabled by remember { mutableStateOf(false) }

    // Лаунчер для вызова системного диалога включения GPS
    val gpsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            isGpsEnabled = true
        }
    }

    // Функция проверки GPS
    fun checkGpsSettings() {
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000).build()
        val builder = LocationSettingsRequest.Builder().addLocationRequest(locationRequest)
        val client = LocationServices.getSettingsClient(context)
        val task = client.checkLocationSettings(builder.build())

        task.addOnSuccessListener {
            isGpsEnabled = true
        }

        task.addOnFailureListener { exception ->
            if (exception is ResolvableApiException) {
                try {
                    val intentSenderRequest = IntentSenderRequest.Builder(exception.resolution).build()
                    gpsLauncher.launch(intentSenderRequest)
                } catch (e: Exception) { /* Игнорируем */ }
            }
        }
    }

    // Проверяем GPS при входе на экран
    LaunchedEffect(Unit) {
        checkGpsSettings()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(mColors.background)
            .systemBarsPadding()
    ) {
        BottomSheetScaffold(
            sheetContent = {
                LazyColumn(modifier = Modifier.fillMaxWidth().height(300.dp)) {
                    items(300) {
                        Text(text = "Точка маршрута №$it", modifier = Modifier.padding(8.dp))
                    }
                }
            },
            sheetPeekHeight = 100.dp // Чтобы часть списка была видна
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Track screen", style = MaterialTheme.typography.headlineMedium)

                    Spacer(modifier = Modifier.height(10.dp))

                    // Визуальный индикатор состояния
                    if (isGpsEnabled) {
                        Text("✅ GPS активен", color = androidx.compose.ui.graphics.Color.Green)
                    } else {
                        Text("❌ GPS выключен", color = androidx.compose.ui.graphics.Color.Red)
                        Button(onClick = { checkGpsSettings() }) {
                            Text("Включить GPS")
                        }
                    }
                }
            }
        }
    }
}