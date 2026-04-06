package com.nebyou.afrochat.domain.models

data class User(
    val username: String,
    val displayName: String,
    val imageUrl: String?,
    val lastSeen: Long,
    val isOnline: Boolean
)
