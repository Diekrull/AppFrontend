package com.gianfranco.appfrontend.data.mapper

import com.gianfranco.appfrontend.data.remote.dto.ProgramDto
import com.gianfranco.appfrontend.domain.model.Program

fun ProgramDto.toDomain(): Program =
    Program(
        id = id,
        userId = userId,
        name = name,
        goal = goal,
        durationWeeks = durationWeeks
    )
