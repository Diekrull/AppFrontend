package com.gianfranco.appfrontend.domain.model

data class AuthSession(
    val token: String,
    val userId: String,
    val role: String
)
