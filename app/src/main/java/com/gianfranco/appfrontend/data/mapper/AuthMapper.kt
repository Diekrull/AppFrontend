package com.gianfranco.appfrontend.data.mapper

import com.gianfranco.appfrontend.data.remote.dto.LoginResponseDto
import com.gianfranco.appfrontend.domain.model.AuthSession

fun LoginResponseDto.toDomain(): AuthSession =
    AuthSession(
        token = token,
        userId = userId,
        role = role
    )
