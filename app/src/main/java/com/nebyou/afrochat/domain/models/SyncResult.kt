package com.nebyou.afrochat.domain.models

sealed class SyncResult {
    object Success : SyncResult()
    data class Failure(val error: Throwable) : SyncResult()
}
