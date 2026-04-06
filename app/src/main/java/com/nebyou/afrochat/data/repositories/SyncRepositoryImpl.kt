package com.nebyou.afrochat.data.repositories

import com.nebyou.afrochat.data.sync.SyncScheduler
import com.nebyou.afrochat.domain.models.SyncResult
import com.nebyou.afrochat.domain.repositories.ISyncRepository
import javax.inject.Inject

class SyncRepositoryImpl @Inject constructor(
    private val syncScheduler: SyncScheduler
) : ISyncRepository {
    
    override suspend fun syncPendingMessages(): SyncResult {
        syncScheduler.triggerImmediateSync()
        return SyncResult.Success
    }
    
    override suspend fun fetchNewMessages(): SyncResult {
        syncScheduler.triggerImmediateSync()
        return SyncResult.Success
    }

    override fun schedulePeriodicSync() {
        syncScheduler.schedulePeriodicSync()
    }

    override fun triggerImmediateSync() {
        syncScheduler.triggerImmediateSync()
    }
}
