package com.pmdm.BaseApps.TaskMaster.ui.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.pmdm.BaseApps.TaskMaster.ui.model.Task
import kotlin.collections.remove
import kotlin.text.set

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onSettingsClick: () -> Unit) {

    // Lista de tareas de ejemplo para la UI.
    // Usamos mutableStateListOf para que la UI se recomponga automáticamente
    // cuando la lista cambie (se añadan, eliminen o modifiquen items).
    val tasks = remember {
        mutableStateListOf(
            Task(1, "Comprar leche", false),
            Task(2, "Hacer el ejercicio de Android", true),
            Task(3, "Pasear al perro", false),
            Task(4, "Llamar al fontanero", false)
        )
    }

    // Estados para controlar la visibilidad de los diálogos.
    var showAddDialog by remember { mutableStateOf(false) }
    // Este estado guardará la tarea que se va a eliminar. Si es `null`, no se muestra el diálogo.
    var taskToDelete by remember { mutableStateOf<Task?>(null) }


    // SOLUCIÓN TODO 2: Conexión del scroll behavior para la AppBar
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    // SOLUCIÓN TODO 1: Estructura de la pantalla con Scaffold
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            // SOLUCIÓN TODO 2: Barra de aplicación superior
            LargeTopAppBar(
                title = { Text("Mis Tareas") },
                scrollBehavior = scrollBehavior,
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(Icons.Default.Settings, contentDescription = "Ajustes")
                    }
                }
            )
        },
        floatingActionButton = {
            // SOLUCIÓN TODO 4: Botón de Acción Flotante (FAB)
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir Tarea")
            }
        }
    ) { innerPadding ->
        // SOLUCIÓN TODO 3: Lista de tareas
        LazyColumn(
            modifier = Modifier.padding(innerPadding)
        ) {
            items(items = tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onCheckedChange = { isChecked ->
                        val index = tasks.indexOf(task)
                        if (index != -1) {
                            tasks[index] = task.copy(isCompleted = isChecked)
                        }
                    },
                    onDeleteClick = { taskToDelete = task }
                )
                HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
            }
        }
    }

    // SOLUCIÓN TODO 5: Diálogo para añadir tarea
    if (showAddDialog) {
        AddTaskDialog(
            onDismissRequest = { showAddDialog = false },
            onTaskAdded = { taskTitle ->
                val newId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                tasks.add(Task(id = newId, title = taskTitle, isCompleted = false))
                showAddDialog = false
            }
        )
    }

    // SOLUCIÓN TODO 6: Diálogo para confirmar eliminación
    if (taskToDelete != null) {
        DeleteConfirmationDialog(
            taskTitle = taskToDelete!!.title,
            onConfirm = {
                tasks.remove(taskToDelete)
                taskToDelete = null
            },
            onDismissRequest = { taskToDelete = null }
        )
    }
}

@Composable
fun TaskItem(
    task: Task,
    onCheckedChange: (Boolean) -> Unit,
    onDeleteClick: () -> Unit
) {
    // Componente: TaskItem
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isCompleted,
            onCheckedChange = onCheckedChange
        )
        Spacer(modifier = Modifier.padding(start = 16.dp))
        Text(
            text = task.title,
            modifier = Modifier.weight(1f),
            textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null
        )
        Spacer(modifier = Modifier.padding(start = 16.dp))
        IconButton(onClick = onDeleteClick) {
            Icon(Icons.Default.Delete, contentDescription = "Eliminar Tarea")
        }
    }
}

@Composable
fun AddTaskDialog(
    onDismissRequest: () -> Unit,
    onTaskAdded: (String) -> Unit
) {
    // Componente: AddTaskDialog
    var taskTitle by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text("Nueva Tarea") },
        text = {
            OutlinedTextField(
                value = taskTitle,
                onValueChange = { taskTitle = it },
                label = { Text("Título de la tarea") },
                singleLine = true
            )
        },
        confirmButton = {
            Button(
                onClick = { onTaskAdded(taskTitle) },
                enabled = taskTitle.isNotBlank()
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun DeleteConfirmationDialog(
    taskTitle: String,
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit
) {
    // Componente: DeleteConfirmationDialog
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text("Confirmar Eliminación") },
        text = { Text("¿Estás seguro de que quieres eliminar la tarea \"$taskTitle\"?") },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text("Eliminar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text("Cancelar")
            }
        }
    )
}