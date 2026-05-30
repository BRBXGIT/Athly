package com.example.domain.run.run

import com.example.domain.run.run.models.DomainRun
import com.example.domain.run.run.models.DomainLocationException
import kotlinx.coroutines.flow.Flow

interface RunRepo {

    val domainRun: Flow<DomainRun>
    val exceptions: Flow<DomainLocationException?>

    fun startService()
    fun continueOrPauseService()
    fun stopService()
    fun restartLocation()
}