@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.track.track

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.design_system.theme.theme.mColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home() {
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
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Track screen", style = MaterialTheme.typography.headlineMedium)
                }
            }
        }
    }
}