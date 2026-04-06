package com.nebyou.afrochat.domain.usecases.chat

import com.nebyou.afrochat.domain.models.Message
import com.nebyou.afrochat.domain.repositories.IChatRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveMessagesUseCase @Inject constructor(
    private val chatRepository: IChatRepository
) {
    operator fun invoke(chatId: String): Flow<List<Message>> {
        return chatRepository.observeMessages(chatId)
    }
}
