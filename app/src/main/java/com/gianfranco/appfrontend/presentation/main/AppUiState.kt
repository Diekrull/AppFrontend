package com.gianfranco.appfrontend.presentation.main

import com.gianfranco.appfrontend.domain.model.Program

data class AppUiState(
    val screen: ScreenState = ScreenState.Auth,
    val username: String = "",
    val password: String = "",
    val programName: String = "",
    val programGoal: String = "",
    val durationWeeks: String = "4",
    val programs: List<Program> = emptyList(),
    val token: String? = null,
    val userRole: String = "",
    val isLoading: Boolean = false,
    val message: String? = null
)
