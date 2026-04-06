package com.nebyou.afrochat.domain.usecases.auth

import com.nebyou.afrochat.domain.repositories.IAuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: IAuthRepository
) {
    suspend operator fun invoke(username: String, passwordHash: String): Result<String> {
        return authRepository.login(username, passwordHash)
    }
}
