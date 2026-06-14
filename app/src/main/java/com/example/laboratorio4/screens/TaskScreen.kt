package com.example.laboratorio4.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.example.laboratorio4.model.Task
import com.example.laboratorio4.viewmodel.GeneralViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(viewModel: GeneralViewModel) {

    var showDialog by remember { mutableStateOf(false) }
    val tasks by viewModel.tasks.collectAsState()
    val context = LocalContext.current

    //Cargar tareas guardadas
    LaunchedEffect(Unit) {
        viewModel.loadTasks(context)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Laboratorio 5") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir")
            }
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ) {

            items(tasks) { task ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {
                            Text("Título: ${task.title}")
                            Text("Descripción: ${task.description}")
                            Text("Fecha: ${task.endDate}")
                        }

                        //BOTÓN ELIMINAR
                        IconButton(
                            onClick = {
                                viewModel.deleteTask(task, context)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Eliminar"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        //DIÁLOGO PARA CREAR TAREA
        if (showDialog) {
            CreateTask(
                onDismiss = { showDialog = false },
                onTaskCreated = { title, description ->

                    val newTask = Task(
                        title = title,
                        description = description,
                        endDate = java.util.Date().toString()
                    )

                    viewModel.addTask(newTask, context)
                    showDialog = false
                }
            )
        }
    }
}

@Composable
fun CreateTask(
    onDismiss: () -> Unit,
    onTaskCreated: (String, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = { onDismiss() },

        confirmButton = {
            Button(onClick = {
                if (title.isNotBlank()) {
                    onTaskCreated(title, description)
                }
            }) {
                Text("Crear")
            }
        },

        dismissButton = {
            Button(onClick = { onDismiss() }) {
                Text("Cancelar")
            }
        },

        title = { Text("Nueva tarea") },

        text = {
            Column {

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Título") }
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Descripción") }
                )
            }
        }
    )
}