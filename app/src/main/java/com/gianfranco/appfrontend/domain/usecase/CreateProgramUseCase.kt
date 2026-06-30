package com.gianfranco.appfrontend.domain.usecase

import com.gianfranco.appfrontend.domain.model.Program
import com.gianfranco.appfrontend.domain.repository.ProgramRepository

class CreateProgramUseCase(
    private val programRepository: ProgramRepository
) {
    suspend operator fun invoke(
        token: String,
        name: String,
        goal: String,
        durationWeeks: Int?
    ): Result<Program> {
        if (name.isBlank() || goal.isBlank() || durationWeeks == null || durationWeeks <= 0) {
            return Result.failure(IllegalArgumentException("Completa nombre, objetivo y duracion valida"))
        }
        return programRepository.createProgram(
            token = token,
            name = name.trim(),
            goal = goal.trim(),
            durationWeeks = durationWeeks
        )
    }
}
