package com.gianfranco.appfrontend.presentation.main.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gianfranco.appfrontend.data.repository.toUserMessage
import com.gianfranco.appfrontend.di.AppUseCases
import com.gianfranco.appfrontend.presentation.main.AppUiState
import com.gianfranco.appfrontend.presentation.main.ScreenState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppViewModel(
    private val useCases: AppUseCases
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    fun onEvent(event: AppUiEvent) {
        when (event) {
            is AppUiEvent.UsernameChanged -> update { copy(username = event.value) }
            is AppUiEvent.PasswordChanged -> update { copy(password = event.value) }
            is AppUiEvent.ProgramNameChanged -> update { copy(programName = event.value) }
            is AppUiEvent.ProgramGoalChanged -> update { copy(programGoal = event.value) }
            is AppUiEvent.DurationWeeksChanged -> {
                update { copy(durationWeeks = event.value.filter(Char::isDigit)) }
            }
            AppUiEvent.LoginClicked -> login()
            AppUiEvent.RegisterClicked -> register()
            AppUiEvent.CreateProgramClicked -> createProgram()
            AppUiEvent.RefreshProgramsClicked -> loadPrograms()
            AppUiEvent.LogoutClicked -> logout()
            AppUiEvent.MessageShown -> update { copy(message = null) }
        }
    }

    private fun register() {
        val state = uiState.value
        viewModelScope.launch {
            setLoading()
            useCases.register(state.username, state.password)
                .onSuccess { update { copy(message = "Usuario registrado. Ahora inicia sesion.") } }
                .onFailure { showError(it) }
            clearLoading()
        }
    }

    private fun login() {
        val state = uiState.value
        viewModelScope.launch {
            setLoading()
            useCases.login(state.username, state.password)
                .onSuccess { session ->
                    update {
                        copy(
                            token = session.token,
                            userRole = session.role,
                            screen = ScreenState.Programs,
                            password = ""
                        )
                    }
                    loadPrograms()
                }
                .onFailure { showError(it) }
            clearLoading()
        }
    }

    private fun loadPrograms() {
        val token = uiState.value.token ?: return
        viewModelScope.launch {
            setLoading()
            useCases.getPrograms(token)
                .onSuccess { programs -> update { copy(programs = programs) } }
                .onFailure { showError(it) }
            clearLoading()
        }
    }

    private fun createProgram() {
        val state = uiState.value
        val token = state.token ?: return
        viewModelScope.launch {
            setLoading()
            useCases.createProgram(
                token = token,
                name = state.programName,
                goal = state.programGoal,
                durationWeeks = state.durationWeeks.toIntOrNull()
            ).onSuccess { program ->
                update {
                    copy(
                        programs = listOf(program) + programs,
                        programName = "",
                        programGoal = "",
                        durationWeeks = "4",
                        message = "Programa creado"
                    )
                }
            }.onFailure { showError(it) }
            clearLoading()
        }
    }

    private fun logout() {
        _uiState.value = AppUiState()
    }

    private fun setLoading() = update { copy(isLoading = true, message = null) }
    private fun clearLoading() = update { copy(isLoading = false) }
    private fun showError(error: Throwable) = update { copy(message = error.toUserMessage()) }

    private fun update(block: AppUiState.() -> AppUiState) {
        _uiState.update { current -> current.block() }
    }
}

class AppViewModelFactory(
    private val useCases: AppUseCases
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppViewModel::class.java)) {
            return AppViewModel(useCases) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
