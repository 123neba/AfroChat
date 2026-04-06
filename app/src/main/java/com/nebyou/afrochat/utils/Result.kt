package com.nebyou.afrochat.utils

sealed class Result<out T> {
    data class Success<out T>(val data: T) : Result<T>()
    data class Error(val exception: Exception) : Result<Nothing>()
    object Loading : Result<Nothing>()
}
// Note: Some places in the scaffolding used standard kotlin.Result which may conflict with this custom one.
// Adapting standard library usage if needed later.
