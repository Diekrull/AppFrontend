package com.gianfranco.appfrontend.presentation.main.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.gianfranco.appfrontend.BuildConfig
import com.gianfranco.appfrontend.presentation.main.AppUiState
import com.gianfranco.appfrontend.presentation.main.components.LoadingOverlay
import com.gianfranco.appfrontend.presentation.main.components.MessageBanner
import com.gianfranco.appfrontend.presentation.main.viewmodel.AppUiEvent

@Composable
fun AuthScreen(
    state: AppUiState,
    onEvent: (AppUiEvent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "AppFrontend",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Frontend Android conectado a AppDatabase",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    OutlinedTextField(
                        value = state.username,
                        onValueChange = { onEvent(AppUiEvent.UsernameChanged(it)) },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Usuario") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = state.password,
                        onValueChange = { onEvent(AppUiEvent.PasswordChanged(it)) },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Contrasena") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { onEvent(AppUiEvent.LoginClicked) },
                            enabled = !state.isLoading,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("Entrar")
                        }
                        OutlinedButton(
                            onClick = { onEvent(AppUiEvent.RegisterClicked) },
                            enabled = !state.isLoading,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Registrar")
                        }
                    }
                }
            }

            Text(
                text = BuildConfig.BACKEND_BASE_URL,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(Modifier.height(4.dp))
            MessageBanner(
                message = state.message,
                onDismiss = { onEvent(AppUiEvent.MessageShown) }
            )
        }

        LoadingOverlay(
            isVisible = state.isLoading,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
