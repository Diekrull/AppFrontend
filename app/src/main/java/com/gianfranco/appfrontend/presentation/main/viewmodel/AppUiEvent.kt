package com.gianfranco.appfrontend.presentation.main.viewmodel

sealed interface AppUiEvent {
    data class UsernameChanged(val value: String) : AppUiEvent
    data class PasswordChanged(val value: String) : AppUiEvent
    data class ProgramNameChanged(val value: String) : AppUiEvent
    data class ProgramGoalChanged(val value: String) : AppUiEvent
    data class DurationWeeksChanged(val value: String) : AppUiEvent
    data object LoginClicked : AppUiEvent
    data object RegisterClicked : AppUiEvent
    data object CreateProgramClicked : AppUiEvent
    data object RefreshProgramsClicked : AppUiEvent
    data object LogoutClicked : AppUiEvent
    data object MessageShown : AppUiEvent
}
