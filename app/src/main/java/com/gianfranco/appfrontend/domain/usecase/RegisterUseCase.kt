package com.gianfranco.appfrontend.domain.usecase

import com.gianfranco.appfrontend.domain.repository.AuthRepository

class RegisterUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(username: String, password: String): Result<Unit> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Ingresa usuario y contrasena"))
        }
        return authRepository.register(username.trim(), password)
    }
}
