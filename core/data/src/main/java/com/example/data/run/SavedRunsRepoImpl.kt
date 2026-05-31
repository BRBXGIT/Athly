package com.example.data.run

import com.example.domain.run.common.DomainPathPoint
import com.example.domain.run.saved.SavedRunsRepo
import com.example.domain.run.saved.models.DomainSavedRun
import com.example.local.runs_db.RunEntity
import com.example.local.runs_db.RunsDao
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlin.run

class SavedRunsRepoImpl(
    private val runsDao: RunsDao,
    moshi: Moshi,
) : SavedRunsRepo {

    override fun getRuns(): Flow<List<DomainSavedRun>> =
        runsDao.getRuns().map { list -> list.map { run -> run.toDomainSavedRun() } }

    override suspend fun getRunById(id: Int?): DomainSavedRun? =
        runsDao.getRunById(id)?.toDomainSavedRun()

    override suspend fun upsertRun(run: DomainSavedRun) {
        runsDao.upsertRun(run.toRunEntity())
    }

    override suspend fun deleteRunById(id: Int) {
        runsDao.deleteRunById(id)
    }

    // --- Mappers ---
    private val listType = Types.newParameterizedType(
        List::class.java,
        DomainPathPoint::class.java
    )
    private val jsonAdapter = moshi.adapter<List<DomainPathPoint>>(listType)

    private fun RunEntity.toDomainSavedRun(): DomainSavedRun =
        DomainSavedRun(
            timeSeconds = this.timeSeconds,
            distanceMeters = this.distanceMeters,
            pathPoints = jsonAdapter.fromJson(this.jsonRoutePoints) ?: emptyList(),
            id = this.id,
            date = this.date,
        )

    private fun DomainSavedRun.toRunEntity() =
        RunEntity(
            date = this.date,
            timeSeconds = this.timeSeconds,
            distanceMeters = this.distanceMeters,
            jsonRoutePoints = jsonAdapter.toJson(this.pathPoints),
        )
}