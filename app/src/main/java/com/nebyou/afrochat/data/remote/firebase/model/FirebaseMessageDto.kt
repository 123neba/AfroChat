package com.nebyou.afrochat.data.remote.firebase.model

data class FirebaseMessageDto(
    val id: String = "",
    val from: String = "",
    val to: String = "",
    val text: String? = null,
    val imageUrl: String? = null,
    val timestamp: Long = 0L,
    val isDeleted: Boolean = false
)
