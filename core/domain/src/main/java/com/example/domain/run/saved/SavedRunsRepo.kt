package com.example.domain.run.saved

import com.example.domain.run.saved.models.DomainSavedRun
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface SavedRunsRepo {

    fun getRuns(): Flow<List<DomainSavedRun>>

    suspend fun getRunById(id: Int?): DomainSavedRun?

    suspend fun upsertRun(run: DomainSavedRun)

    suspend fun deleteRunById(id: Int)
}