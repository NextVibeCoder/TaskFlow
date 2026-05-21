package com.example.taskflowprueba.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.taskflowprueba.model.Priority
import com.example.taskflowprueba.model.Status
import com.example.taskflowprueba.viewmodel.TaskViewModel

@Composable
fun MainScreen(
    viewModel: TaskViewModel = viewModel(),
    onNavigateToDetail: (Int) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextField(
            value = viewModel.title,
            onValueChange = { viewModel.onTitleChange(it) },
            label = { Text("Título de la tarea") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = viewModel.id,
            onValueChange = { viewModel.onIdChange(it) },
            label = { Text("ID de la tarea (Numérico)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = { viewModel.addTask() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar tarea")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.tasks) { task ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color.LightGray, MaterialTheme.shapes.medium)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        var colorEstado = Color.Black
                        if (task.status == Status.PENDIENTE) {
                            colorEstado = Color.Red
                        } else if (task.status == Status.EN_PROGRESO) {
                            colorEstado = Color(0xFFFBC02D)
                        } else if (task.status == Status.COMPLETADA) {
                            colorEstado = Color(0xFF388E3C)
                        }

                        var colorPrioridad = Color.Black
                        if (task.priority == Priority.ALTO) {
                            colorPrioridad = Color.Red
                        } else if (task.priority == Priority.MEDIO) {
                            colorPrioridad = Color(0xFFFBC02D)
                        } else if (task.priority == Priority.BAJO) {
                            colorPrioridad = Color(0xFF388E3C)
                        }

                        Text(text = "ID: ${task.id}", style = MaterialTheme.typography.bodySmall)
                        Text(text = "Título: ${task.title}", style = MaterialTheme.typography.titleMedium)
                        Text(text = "Estado: ${task.status}", color = colorEstado, style = MaterialTheme.typography.bodyMedium)
                        Text(text = "Prioridad: ${task.priority}", color = colorPrioridad, style = MaterialTheme.typography.bodyMedium)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Button(onClick = { onNavigateToDetail(task.id) }) {
                                Text("Detalles")
                            }
                            Button(onClick = { viewModel.removeTask(task) }) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}
