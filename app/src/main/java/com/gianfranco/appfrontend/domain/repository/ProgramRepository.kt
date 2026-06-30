package com.gianfranco.appfrontend.domain.repository

import com.gianfranco.appfrontend.domain.model.Program

interface ProgramRepository {
    suspend fun getPrograms(token: String): Result<List<Program>>
    suspend fun createProgram(token: String, name: String, goal: String, durationWeeks: Int): Result<Program>
}
