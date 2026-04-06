package com.nebyou.afrochat.domain.usecases.sync

import com.nebyou.afrochat.domain.models.SyncResult
import com.nebyou.afrochat.domain.repositories.ISyncRepository
import javax.inject.Inject

class SyncPendingMessagesUseCase @Inject constructor(
    private val syncRepository: ISyncRepository
) {
    suspend operator fun invoke(): SyncResult {
        return syncRepository.syncPendingMessages()
    }
}
