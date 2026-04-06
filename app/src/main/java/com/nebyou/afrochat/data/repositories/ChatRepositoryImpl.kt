package com.nebyou.afrochat.data.repositories

import com.nebyou.afrochat.data.local.database.MessageDao
import com.nebyou.afrochat.data.local.database.OutboxDao
import com.nebyou.afrochat.data.remote.mappers.toDomain
import com.nebyou.afrochat.data.remote.mappers.toEntity
import com.nebyou.afrochat.data.remote.mappers.toOutboxEntity
import com.nebyou.afrochat.data.sync.SyncScheduler
import com.nebyou.afrochat.domain.models.Message
import com.nebyou.afrochat.domain.repositories.IChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val messageDao: MessageDao,
    private val outboxDao: OutboxDao,
    private val syncScheduler: SyncScheduler
) : IChatRepository {

    override suspend fun sendMessage(message: Message): Result<Unit> {
        try {
            outboxDao.insert(message.toOutboxEntity())
            messageDao.insert(message.toEntity())
            syncScheduler.triggerImmediateSync()
            return Result.success(Unit)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    override fun observeMessages(chatId: String): Flow<List<Message>> {
        return messageDao.observeMessages(chatId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun deleteMessage(messageId: String): Result<Unit> {
        messageDao.softDelete(messageId)
        syncScheduler.triggerImmediateSync()
        return Result.success(Unit)
    }
}
