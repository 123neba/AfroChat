package com.nebyou.afrochat.domain.usecases.chat

import com.nebyou.afrochat.domain.repositories.IChatRepository
import javax.inject.Inject

class DeleteMessageUseCase @Inject constructor(
    private val chatRepository: IChatRepository
) {
    suspend operator fun invoke(messageId: String): Result<Unit> {
        return chatRepository.deleteMessage(messageId)
    }
}
