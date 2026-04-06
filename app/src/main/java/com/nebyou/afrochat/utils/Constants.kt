package com.nebyou.afrochat.utils

object Constants {
    const val SYNC_INTERVAL_MINUTES = 15L
    const val MAX_RETRIES = 5
    const val IMAGE_MAX_SIZE_KB = 50
    const val OFFLINE_QUEUE_LIMIT = 10000
    const val MESSAGE_TEXT_LIMIT = 4096

    // Firebase Paths
    const val PATH_USERS = "users"
    const val PATH_MESSAGES = "messages"
    const val PATH_USER_CHATS = "userChats"
}
