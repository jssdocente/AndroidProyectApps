package com.pmdm.BaseApps.TaskMaster.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import com.pmdm.BaseApps.TaskMaster.ui.model.Task

@Composable
fun HomeScreen(onSettingsClick: () -> Unit) {

    // Lista de tareas de ejemplo para la UI.
    // En una app real, esto vendría de una base de datos o una API.
    val tasks = remember {
        mutableStateListOf(
            Task(1, "Comprar leche", false),
            Task(2, "Hacer el ejercicio de Android", true),
            Task(3, "Pasear al perro", false),
            Task(4, "Llamar al fontanero", false)
        )
    }

    // TODO 1: ESTRUCTURA DE LA PANTALLA
    // Usa un `Scaffold` para estructurar la pantalla.
    // Deberá tener un `topBar` y un `floatingActionButton`.

    // TODO 2: BARRA DE APLICACIÓN SUPERIOR
    // Dentro del `topBar` del Scaffold, añade una `LargeTopAppBar` (o `MediumTopAppBar`).
    // - Dale un título, por ejemplo, "Mis Tareas".
    // - Añade un `scrollBehavior` para que la barra reaccione al hacer scroll.
    //   (Recuerda conectar el behavior al Scaffold con `Modifier.nestedScroll`).
    // - Añade un `IconButton` en las `actions` con un icono de `Settings` que llame
    //   a la función `onSettingsClick` cuando se pulse.

    // TODO 3: LISTA DE TAREAS
    // En el contenido del `Scaffold`, usa una `LazyColumn` para mostrar la lista de `tasks`.
    // Cada item de la lista debe ser una `Row` que contenga:
    // - Un `Checkbox` para marcar la tarea como completada.
    // - Un `Text` con el título de la tarea.
    // - Un `IconButton` con un icono de `Delete` para eliminar la tarea.

    // TODO 4: BOTÓN DE ACCIÓN FLOTANTE (FAB)
    // En el slot `floatingActionButton` del Scaffold, añade un `FloatingActionButton`.
    // - Dale un icono de `Add`.
    // - Su `onClick` deberá mostrar el diálogo para añadir una nueva tarea.

    // TODO 5: DIÁLOGO PARA AÑADIR TAREA
    // - Crea una variable de estado booleana (`showAddDialog`) para controlar su visibilidad.
    // - Cuando el FAB se pulse, pon `showAddDialog` a `true`.
    // - Implementa un `AlertDialog` que se muestre si `showAddDialog` es `true`.
    // - Este diálogo debe ser como el `CustomInputDialogScreen` que hemos creado:
    //   - Un `TextField` para que el usuario escriba el nombre de la nueva tarea.
    //   - Un botón "Guardar" que añada la nueva tarea a la lista `tasks` y cierre el diálogo.
    //   - Un botón "Cancelar" que simplemente cierre el diálogo.

    // TODO 6: DIÁLOGO PARA CONFIRMAR ELIMINACIÓN
    // - Cuando se pulse el `IconButton` de eliminar en una tarea, no la elimines directamente.
    // - Muestra un `BasicAlertDialog` para confirmar la acción.
    // - El diálogo debe preguntar "¿Estás seguro?".
    // - Si el usuario pulsa "Eliminar", entonces elimina la tarea de la lista y cierra el diálogo.
    // - Si pulsa "Cancelar", solo cierra el diálogo.
    //   (Pista: necesitarás un estado para controlar la visibilidad de este diálogo y
    //   otro para saber qué tarea estás a punto de eliminar).
}