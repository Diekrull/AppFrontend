package com.gianfranco.appfrontend.data.remote.dto

data class CreateProgramRequestDto(
    val name: String,
    val goal: String,
    val durationWeeks: Int
)

data class ProgramDto(
    val id: String,
    val userId: String,
    val name: String,
    val goal: String,
    val durationWeeks: Int
)
