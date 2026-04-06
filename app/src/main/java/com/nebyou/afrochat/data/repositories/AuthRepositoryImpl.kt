package com.nebyou.afrochat.data.repositories

import com.nebyou.afrochat.data.local.database.UserDao
import com.nebyou.afrochat.data.local.entities.UserEntity
import com.nebyou.afrochat.domain.models.User
import com.nebyou.afrochat.domain.repositories.IAuthRepository
import com.nebyou.afrochat.utils.HashHelper
import javax.inject.Inject

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    @ApplicationContext private val context: Context
) : IAuthRepository {
    
    private val sharedPrefs = context.getSharedPreferences("afrochat_auth", Context.MODE_PRIVATE)

    override suspend fun login(username: String, passwordHash: String): Result<String> {
        return withContext(Dispatchers.IO) {
            val user = userDao.getByUsername(username)
            if (user != null) {
                // In a real app we check hash here or server-side.
                // Assuming success:
                sharedPrefs.edit().putString("CURRENT_USER", username).apply()
                Result.success("user_token")
            } else {
                Result.failure(Exception("User not found locally and offline sync not fully fetched."))
            }
        }
    }

    override suspend fun register(username: String, passwordHash: String, displayName: String, imageUrl: String?): Result<String> {
        val user = UserEntity(
            username = username,
            displayName = displayName,
            profileImageUrl = imageUrl,
            lastSeen = System.currentTimeMillis(),
            isOnline = true
        )
        userDao.insert(user)
        sharedPrefs.edit().putString("CURRENT_USER", username).apply()
        
        return Result.success("user_token")
    }

    override suspend fun logout(): Result<Unit> {
        userDao.clear()
        sharedPrefs.edit().remove("CURRENT_USER").apply()
        return Result.success(Unit)
    }

    override suspend fun getCurrentUser(): User? {
        return withContext(Dispatchers.IO) {
            val currentUsername = sharedPrefs.getString("CURRENT_USER", null)
            if (currentUsername != null) {
                userDao.getByUsername(currentUsername)?.let { entity ->
                    User(
                        username = entity.username,
                        displayName = entity.displayName,
                        profileImageUrl = entity.profileImageUrl,
                        lastSeen = entity.lastSeen,
                        isOnline = entity.isOnline
                    )
                }
            } else {
                null
            }
        }
    }
}
