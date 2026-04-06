package com.nebyou.afrochat.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "messages",
    indices = [Index(value = ["chatRoomId", "timestamp"], orders = [Index.Order.DESC])]
)
data class MessageEntity(
    @PrimaryKey
    val id: String,
    val chatRoomId: String,
    val senderUsername: String,
    val receiverUsername: String,
    val text: String?,
    val imageUrl: String?,
    val timestamp: Long,
    val status: String,
    val isDeleted: Boolean = false
)
