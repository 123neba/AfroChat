package com.nebyou.afrochat.domain.usecases.auth

import com.nebyou.afrochat.domain.repositories.IAuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: IAuthRepository
) {
    suspend operator fun invoke(username: String, passwordHash: String, displayName: String, imageUrl: String?): Result<String> {
        return authRepository.register(username, passwordHash, displayName, imageUrl)
    }
}
