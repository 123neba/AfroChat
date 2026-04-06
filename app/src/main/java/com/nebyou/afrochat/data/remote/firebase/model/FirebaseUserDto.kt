package com.nebyou.afrochat.data.remote.firebase.model

data class FirebaseUserDto(
    val username: String = "",
    val displayName: String? = null,
    val profileImageUrl: String? = null,
    val lastSeen: Long = 0L,
    val isOnline: Boolean = false,
    val passwordHash: String? = null // Server only mostly, but part of schema
)
