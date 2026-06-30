package com.gianfranco.appfrontend.domain.model

data class Program(
    val id: String,
    val userId: String,
    val name: String,
    val goal: String,
    val durationWeeks: Int
)
