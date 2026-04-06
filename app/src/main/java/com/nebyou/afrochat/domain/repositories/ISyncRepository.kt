package com.nebyou.afrochat.domain.repositories

import com.nebyou.afrochat.domain.models.SyncResult

interface ISyncRepository {
    suspend fun syncPendingMessages(): SyncResult
    suspend fun fetchNewMessages(): SyncResult
    fun schedulePeriodicSync()
    fun triggerImmediateSync()
}
