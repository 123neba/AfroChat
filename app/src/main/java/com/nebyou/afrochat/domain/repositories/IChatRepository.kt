package com.nebyou.afrochat.domain.repositories

import com.nebyou.afrochat.domain.models.Message
import kotlinx.coroutines.flow.Flow

interface IChatRepository {
    suspend fun sendMessage(message: Message): Result<Unit>
    fun observeMessages(chatId: String): Flow<List<Message>>
    suspend fun deleteMessage(messageId: String): Result<Unit>
}
