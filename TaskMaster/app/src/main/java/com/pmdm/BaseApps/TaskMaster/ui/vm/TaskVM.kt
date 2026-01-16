package com.pmdm.BaseApps.TaskMaster.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pmdm.BaseApps.TaskMaster.ui.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado inmutable que la pantalla Home consume desde el ViewModel.
 *
 * Didáctica:
 * - Mantener la UI leyendo un único objeto de estado inmutable simplifica la recomposición y testing.
 * - El ViewModel es el único responsable de modificar este estado, la UI solo emite eventos.
 */
data class HomeUiState(
    val tasks: List<Task> = emptyList(),
    val showAddDialog: Boolean = false,
    val taskToDelete: Task? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)

/**
 * ViewModel para la pantalla Home.
 *
 * Didáctica:
 * - El ViewModel mantiene el estado de UI (HomeUiState) y expone métodos/intents para modificarlo.
 * - En esta fase NO usamos repositorios: los datos están en memoria dentro del ViewModel.
 * - La UI (Compose) observa [uiState] y emite eventos llamando a las funciones públicas.
 */
class TaskVM : ViewModel() {

    // Estado interno mutable. La UI debe observar sólo la versión inmutable (StateFlow).
    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    // Fuente de datos en memoria para esta fase de aprendizaje.
    private val tasks = mutableListOf(
        Task(1, "Comprar leche", false),
        Task(2, "Hacer el ejercicio de Android", true),
        Task(3, "Pasear al perro", false),
        Task(4, "Llamar al fontanero", false),
    )

    private var nextId = tasks.maxOfOrNull { it.id }?.plus(1) ?: 1

    init {
        // Cargamos datos iniciales simulando una fuente local.
        viewModelScope.launch {
            _uiState.update { it.copy(tasks = tasks.toList(), isLoading = false) }
        }
    }

    // Intents/acciones que la UI puede disparar
    fun onAddClick() {
        _uiState.update { it.copy(showAddDialog = true) }
    }

    fun onDismissAdd() {
        _uiState.update { it.copy(showAddDialog = false) }
    }

    fun onConfirmAdd(title: String) {
        if (title.isBlank()) return
        // Añadimos en memoria y publicamos el nuevo estado inmutable.
        val newTask = Task(nextId++, title.trim(), false)
        tasks.add(newTask)
        _uiState.update { it.copy(tasks = tasks.toList(), showAddDialog = false) }
    }

    fun onToggleCompleted(taskId: Int, completed: Boolean) {
        val index = tasks.indexOfFirst { it.id == taskId }
        if (index >= 0) {
            tasks[index] = tasks[index].copy(isCompleted = completed)
            _uiState.update { it.copy(tasks = tasks.toList()) }
        }
    }

    fun onDeleteClick(task: Task) {
        _uiState.update { it.copy(taskToDelete = task) }
    }

    fun onDismissDelete() {
        _uiState.update { it.copy(taskToDelete = null) }
    }

    fun onConfirmDelete() {
        val task = _uiState.value.taskToDelete ?: return
        tasks.removeAll { it.id == task.id }
        _uiState.update { it.copy(tasks = tasks.toList(), taskToDelete = null) }
    }
}