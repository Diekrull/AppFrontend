package com.gianfranco.appfrontend.presentation.main

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gianfranco.appfrontend.presentation.main.screen.AuthScreen
import com.gianfranco.appfrontend.presentation.main.screen.ProgramsScreen
import com.gianfranco.appfrontend.presentation.main.viewmodel.AppUiEvent
import com.gianfranco.appfrontend.presentation.main.viewmodel.AppViewModel

@Composable
fun AppScreen(viewModel: AppViewModel) {
    val state = viewModel.uiState.collectAsStateWithLifecycle().value

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when (state.screen) {
            ScreenState.Auth -> AuthScreen(
                state = state,
                onEvent = viewModel::onEvent
            )
            ScreenState.Programs -> ProgramsScreen(
                state = state,
                onEvent = viewModel::onEvent
            )
        }
    }
}
