package com.gianfranco.appfrontend.domain.usecase

import com.gianfranco.appfrontend.domain.model.AuthSession
import com.gianfranco.appfrontend.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(username: String, password: String): Result<AuthSession> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Ingresa usuario y contrasena"))
        }
        return authRepository.login(username.trim(), password)
    }
}
