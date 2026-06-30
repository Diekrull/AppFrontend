package com.gianfranco.appfrontend.data.repository

import com.gianfranco.appfrontend.data.mapper.toDomain
import com.gianfranco.appfrontend.data.remote.api.AppDatabaseApi
import com.gianfranco.appfrontend.data.remote.dto.LoginRequestDto
import com.gianfranco.appfrontend.data.remote.dto.RegisterRequestDto
import com.gianfranco.appfrontend.domain.model.AuthSession
import com.gianfranco.appfrontend.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val api: AppDatabaseApi
) : AuthRepository {
    override suspend fun register(username: String, password: String, role: String): Result<Unit> =
        runCatching {
            val response = api.register(RegisterRequestDto(username, password, role))
            Unit.requireSuccess(response, "Registro")
        }

    override suspend fun login(username: String, password: String): Result<AuthSession> =
        runCatching {
            api.login(LoginRequestDto(username, password))
                .requireBodyOrError("Login")
                .toDomain()
        }
}
