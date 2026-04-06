package com.nebyou.afrochat.domain.usecases.auth

import com.nebyou.afrochat.domain.repositories.IAuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val authRepository: IAuthRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return authRepository.logout()
    }
}
