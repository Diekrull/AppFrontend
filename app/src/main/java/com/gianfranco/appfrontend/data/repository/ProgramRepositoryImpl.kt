package com.gianfranco.appfrontend.data.repository

import com.gianfranco.appfrontend.data.mapper.toDomain
import com.gianfranco.appfrontend.data.remote.api.AppDatabaseApi
import com.gianfranco.appfrontend.data.remote.dto.CreateProgramRequestDto
import com.gianfranco.appfrontend.domain.model.Program
import com.gianfranco.appfrontend.domain.repository.ProgramRepository

class ProgramRepositoryImpl(
    private val api: AppDatabaseApi
) : ProgramRepository {
    override suspend fun getPrograms(token: String): Result<List<Program>> =
        runCatching {
            api.getPrograms(token.asBearer())
                .requireBodyOrError("Carga de programas")
                .map { it.toDomain() }
        }

    override suspend fun createProgram(
        token: String,
        name: String,
        goal: String,
        durationWeeks: Int
    ): Result<Program> =
        runCatching {
            api.createProgram(
                authorization = token.asBearer(),
                request = CreateProgramRequestDto(name, goal, durationWeeks)
            ).requireBodyOrError("Creacion de programa")
                .toDomain()
        }

    private fun String.asBearer(): String = "Bearer $this"
}
