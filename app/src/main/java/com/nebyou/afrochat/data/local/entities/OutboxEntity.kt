package com.nebyou.afrochat.data.local.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "outbox",
    indices = [Index("retryCount")]
)
data class OutboxEntity(
    @PrimaryKey
    val id: String,
    val chatRoomId: String,
    val senderUsername: String,
    val receiverUsername: String,
    val text: String?,
    val imageLocalUri: String?,
    val timestamp: Long,
    val retryCount: Int = 0,
    val status: String = "PENDING",
    val lastError: String? = null
)
