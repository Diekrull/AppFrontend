package com.gianfranco.appfrontend.data.remote.dto

data class RegisterRequestDto(
    val username: String,
    val password: String,
    val role: String = "USER"
)

data class LoginRequestDto(
    val username: String,
    val password: String
)

data class LoginResponseDto(
    val token: String,
    val userId: String,
    val role: String
)
