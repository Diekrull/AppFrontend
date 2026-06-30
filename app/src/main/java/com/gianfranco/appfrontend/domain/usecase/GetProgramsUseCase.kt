package com.gianfranco.appfrontend.domain.usecase

import com.gianfranco.appfrontend.domain.model.Program
import com.gianfranco.appfrontend.domain.repository.ProgramRepository

class GetProgramsUseCase(
    private val programRepository: ProgramRepository
) {
    suspend operator fun invoke(token: String): Result<List<Program>> =
        programRepository.getPrograms(token)
}
