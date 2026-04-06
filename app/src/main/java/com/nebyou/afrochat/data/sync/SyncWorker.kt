package com.nebyou.afrochat.data.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.nebyou.afrochat.data.local.database.MessageDao
import com.nebyou.afrochat.data.local.database.OutboxDao
import com.nebyou.afrochat.data.local.database.SyncMetadataDao
import com.nebyou.afrochat.data.remote.firebase.FirebaseRealtimeDataSource
import com.nebyou.afrochat.data.remote.mappers.toDto
import com.nebyou.afrochat.data.remote.mappers.toEntity
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.delay

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val outboxDao: OutboxDao,
    private val messageDao: MessageDao,
    private val firebaseRemote: FirebaseRealtimeDataSource,
    private val syncMetadataDao: SyncMetadataDao
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            // 1. Upload pending messages
            val pending = outboxDao.getPending()
            for (msg in pending) {
                val result = firebaseRemote.sendMessage(msg.chatRoomId, msg.toDto())
                if (result.isSuccess) {
                    outboxDao.updateStatus(msg.id, "SENT")
                    messageDao.updateStatus(msg.id, "SENT")
                } else {
                    outboxDao.incrementRetry(msg.id)
                    if (msg.retryCount >= 5) {
                        outboxDao.updateStatus(msg.id, "FAILED")
                        messageDao.updateStatus(msg.id, "FAILED")
                    }
                }
            }
            
            // 2. Fetch new messages
            var lastSync = syncMetadataDao.getLong("lastMessageTimestamp") ?: 0L
            val chatRoomIds = messageDao.getDistinctChatRoomIds()
            var latestTimestamp = lastSync
            
            for (chatId in chatRoomIds) {
                val newMessages = firebaseRemote.fetchMessagesByChat(chatId, lastSync)
                newMessages.forEach { dto ->
                    messageDao.insert(dto.toEntity(chatId))
                    if (dto.timestamp > latestTimestamp) {
                        latestTimestamp = dto.timestamp
                    }
                }
            }
            syncMetadataDao.putLong("lastMessageTimestamp", latestTimestamp)
            
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
