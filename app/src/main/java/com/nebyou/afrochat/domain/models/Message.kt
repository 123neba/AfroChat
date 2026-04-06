package com.nebyou.afrochat.domain.models

data class Message(
    val id: String,
    val chatId: String,
    val senderUsername: String,
    val receiverUsername: String,
    val text: String?,
    val imageUrl: String?,
    val timestamp: Long,
    val status: MessageStatus,
    val isDeleted: Boolean = false
)

enum class MessageStatus {
    PENDING, SENT, DELIVERED, READ, FAILED
}
