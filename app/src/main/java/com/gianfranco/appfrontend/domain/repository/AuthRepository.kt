package com.gianfranco.appfrontend.domain.repository

import com.gianfranco.appfrontend.domain.model.AuthSession

interface AuthRepository {
    suspend fun register(username: String, password: String, role: String = "USER"): Result<Unit>
    suspend fun login(username: String, password: String): Result<AuthSession>
}
