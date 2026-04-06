package com.nebyou.afrochat.data.remote.mappers

import com.nebyou.afrochat.data.local.entities.MessageEntity
import com.nebyou.afrochat.data.local.entities.OutboxEntity
import com.nebyou.afrochat.data.remote.firebase.model.FirebaseMessageDto
import com.nebyou.afrochat.domain.models.Message
import com.nebyou.afrochat.domain.models.MessageStatus

fun MessageEntity.toDomain() = Message(
    id = id,
    chatId = chatRoomId,
    senderUsername = senderUsername,
    receiverUsername = receiverUsername,
    text = text,
    imageUrl = imageUrl,
    timestamp = timestamp,
    status = MessageStatus.valueOf(status),
    isDeleted = isDeleted
)

fun Message.toEntity() = MessageEntity(
    id = id,
    chatRoomId = chatId,
    senderUsername = senderUsername,
    receiverUsername = receiverUsername,
    text = text,
    imageUrl = imageUrl,
    timestamp = timestamp,
    status = status.name,
    isDeleted = isDeleted
)

fun Message.toOutboxEntity(imageLocalUri: String? = null) = OutboxEntity(
    id = id,
    chatRoomId = chatId,
    senderUsername = senderUsername,
    receiverUsername = receiverUsername,
    text = text,
    imageLocalUri = imageLocalUri,
    timestamp = timestamp,
    status = "PENDING"
)

fun OutboxEntity.toDto() = FirebaseMessageDto(
    id = id,
    from = senderUsername,
    to = receiverUsername,
    text = text,
    imageUrl = null, // Set after upload if localUri exists
    timestamp = timestamp,
    isDeleted = false
)

fun FirebaseMessageDto.toEntity(chatId: String) = MessageEntity(
    id = id,
    chatRoomId = chatId,
    senderUsername = from,
    receiverUsername = to,
    text = text,
    imageUrl = imageUrl,
    timestamp = timestamp,
    status = "DELIVERED",
    isDeleted = isDeleted
)
