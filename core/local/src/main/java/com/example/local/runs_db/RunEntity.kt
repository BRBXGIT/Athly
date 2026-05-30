package com.example.local.runs_db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RunEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val date: Long,
    val timeSeconds: Long,
    val distanceMeters: Float,
    val jsonRoutePoints: String,
)
