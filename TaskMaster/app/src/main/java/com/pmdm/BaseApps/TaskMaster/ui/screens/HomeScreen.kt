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
import androidx.compose.runtime.collectAsState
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

/**
 * Pantalla principal que muestra la lista de tareas.
 *
 * Objetivos didácticos:
 * - Practicar el patrón de diseño de pantallas en Compose usando Scaffold (MD3).
 * - Entender cómo `remember` y los tipos de estado de Compose (mutableStateOf/mutableStateListOf)
 *   disparan recomposiciones cuando cambia el estado.
 * - Ver cómo estructurar UI + diálogos controlados por estado.
 * - Clave pedagógica: en un proyecto real, este estado debería vivir en un ViewModel (MVVM) y
 *   la UI debería ser “stateless”. Aquí se mantiene local para simplificar el aprendizaje inicial.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onSettingsClick: () -> Unit,
    // Obtenemos el ViewModel por pantalla. En producción podríamos usar Hilt; aquí usamos viewModel().
    viewModel: com.pmdm.BaseApps.TaskMaster.ui.vm.TaskVM = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    // La UI observa el estado expuesto por el ViewModel. Usamos collectAsStateWithLifecycle para ser conscientes del ciclo de vida.
    val uiState by viewModel.uiState.collectAsState()

    // Comportamiento de scroll para la AppBar
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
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
            FloatingActionButton(onClick = { viewModel.onAddClick() }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir Tarea")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding)
        ) {
            items(items = uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onCheckedChange = { isChecked ->
                        viewModel.onToggleCompleted(task.id, isChecked)
                    },
                    onDeleteClick = {
                        viewModel.onDeleteClick(task)
                    }
                )
                HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
            }
        }
    }

    if (uiState.showAddDialog) {
        AddTaskDialog(
            onDismiss = { viewModel.onDismissAdd() },
            onTaskAdd = { title -> viewModel.onConfirmAdd(title) }
        )
    }

    uiState.taskToDelete?.let { task ->
        DeleteConfirmationDialog(
            taskTitle = task.title,
            onDismiss = { viewModel.onDismissDelete() },
            onConfirm = { viewModel.onConfirmDelete() }
        )
    }
}

/**
 * Item de la lista que representa una tarea.
 *
 * Puntos didácticos:
 * - State hoisting: este componente no guarda el estado de la tarea; recibe callbacks
 *   para informar cambios. Así se puede reutilizar y testear fácilmente.
 * - Accesibilidad: `contentDescription` en el icono de eliminar.
 */
@Composable
fun TaskItem(
    task: Task,
    onCheckedChange: (Boolean) -> Unit,
    onDeleteClick: () -> Unit
) {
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

/**
 * Diálogo para introducir una nueva tarea.
 *
 * Enseñanzas clave:
 * - Gestión de estado local con `remember` para el texto del campo.
 * - Validación simple: se deshabilita el botón Guardar si el campo está vacío.
 * - El componente no sabe cómo se guarda la tarea; delega esa responsabilidad en `onTaskAdd`.
 */
@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    onTaskAdd: (String) -> Unit
) {
    var taskTitle by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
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
                onClick = { onTaskAdd(taskTitle) },
                enabled = taskTitle.isNotBlank()
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun DeleteConfirmationDialog(
    taskTitle: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Confirmar Eliminación") },
        text = { Text("¿Estás seguro de que quieres eliminar la tarea \"$taskTitle\"?") },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text("Eliminar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}