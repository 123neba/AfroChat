package com.nebyou.afrochat.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val username: String,
    val displayName: String?,
    val profileImageUrl: String?,
    val lastSeen: Long?,
    val isOnline: Boolean = false
)
