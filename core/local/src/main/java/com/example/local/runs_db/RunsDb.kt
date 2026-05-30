package com.example.local.runs_db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [RunEntity::class],
    version = 1,
)
abstract class RunsDb : RoomDatabase() {

    abstract fun runsDao(): RunsDao
}