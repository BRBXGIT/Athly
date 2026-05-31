package com.example.local.runs_db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RunsDao {

    @Query("SELECT * FROM runentity")
    fun getRuns(): Flow<List<RunEntity>>

    @Query("SELECT * FROM runentity WHERE id = :id")
    suspend fun getRunById(id: Int?): RunEntity?

    @Upsert
    suspend fun upsertRun(runEntity: RunEntity)

    @Query("DELETE FROM runentity WHERE id = :id")
    suspend fun deleteRunById(id: Int)
}