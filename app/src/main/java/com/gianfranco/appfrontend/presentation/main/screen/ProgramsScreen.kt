package com.gianfranco.appfrontend.presentation.main.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.gianfranco.appfrontend.domain.model.Program
import com.gianfranco.appfrontend.presentation.main.AppUiState
import com.gianfranco.appfrontend.presentation.main.components.LoadingOverlay
import com.gianfranco.appfrontend.presentation.main.components.MessageBanner
import com.gianfranco.appfrontend.presentation.main.viewmodel.AppUiEvent

@Composable
fun ProgramsScreen(
    state: AppUiState,
    onEvent: (AppUiEvent) -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item { ProgramsHeader(state, onEvent) }
            item { ProgramForm(state, onEvent) }
            item { ProgramListHeader(state, onEvent) }
            if (state.programs.isEmpty()) {
                item { EmptyProgramsCard() }
            } else {
                items(state.programs, key = { it.id }) { program ->
                    ProgramCard(program)
                }
            }
            item {
                MessageBanner(
                    message = state.message,
                    onDismiss = { onEvent(AppUiEvent.MessageShown) }
                )
            }
        }

        LoadingOverlay(
            isVisible = state.isLoading,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
private fun ProgramsHeader(
    state: AppUiState,
    onEvent: (AppUiEvent) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Programas",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${state.username} - ${state.userRole}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        OutlinedButton(onClick = { onEvent(AppUiEvent.LogoutClicked) }) {
            Text("Salir")
        }
    }
}

@Composable
private fun ProgramForm(
    state: AppUiState,
    onEvent: (AppUiEvent) -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Nuevo programa",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            OutlinedTextField(
                value = state.programName,
                onValueChange = { onEvent(AppUiEvent.ProgramNameChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Nombre") },
                singleLine = true
            )
            OutlinedTextField(
                value = state.programGoal,
                onValueChange = { onEvent(AppUiEvent.ProgramGoalChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Objetivo") },
                minLines = 2
            )
            OutlinedTextField(
                value = state.durationWeeks,
                onValueChange = { onEvent(AppUiEvent.DurationWeeksChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Duracion en semanas") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            Button(
                onClick = { onEvent(AppUiEvent.CreateProgramClicked) },
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear programa")
            }
        }
    }
}

@Composable
private fun ProgramListHeader(
    state: AppUiState,
    onEvent: (AppUiEvent) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Mis programas",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "${state.programs.size} registrados",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        OutlinedButton(
            onClick = { onEvent(AppUiEvent.RefreshProgramsClicked) },
            enabled = !state.isLoading
        ) {
            Text("Actualizar")
        }
    }
}

@Composable
private fun EmptyProgramsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "No hay programas todavia",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Crea el primero desde el formulario superior.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

@Composable
private fun ProgramCard(program: Program) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = program.name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${program.durationWeeks} sem.",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(text = program.goal, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
