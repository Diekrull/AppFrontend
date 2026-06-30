package com.gianfranco.appfrontend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.gianfranco.appfrontend.presentation.main.AppScreen
import com.gianfranco.appfrontend.presentation.main.viewmodel.AppViewModel
import com.gianfranco.appfrontend.presentation.main.viewmodel.AppViewModelFactory
import com.gianfranco.appfrontend.presentation.theme.AppFrontendTheme

class MainActivity : ComponentActivity() {
    private val viewModel: AppViewModel by viewModels {
        val app = application as AppFrontendApplication
        AppViewModelFactory(app.container.appUseCases)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppFrontendTheme {
                AppScreen(viewModel = viewModel)
            }
        }
    }
}
