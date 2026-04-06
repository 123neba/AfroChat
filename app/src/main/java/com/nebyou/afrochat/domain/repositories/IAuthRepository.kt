package com.nebyou.afrochat.domain.repositories

import com.nebyou.afrochat.domain.models.User

interface IAuthRepository {
    suspend fun login(username: String, passwordHash: String): Result<String>
    suspend fun register(username: String, passwordHash: String, displayName: String, imageUrl: String?): Result<String>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUser(): User?
}
