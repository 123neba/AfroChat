package com.nebyou.afrochat.domain.usecases.chat

import com.nebyou.afrochat.domain.models.Message
import com.nebyou.afrochat.domain.repositories.IChatRepository
import javax.inject.Inject

class SendMessageUseCase @Inject constructor(
    private val chatRepository: IChatRepository
) {
    suspend operator fun invoke(message: Message): Result<Unit> {
        return chatRepository.sendMessage(message)
    }
}
