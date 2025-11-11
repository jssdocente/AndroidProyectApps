package com.pmdm.BaseApps.TaskMaster.ui.screens
import androidx.compose.runtime.Composable

@Composable
fun SettingsScreen(onNavigateBack: () -> Unit) {

    // TODO 1: ESTRUCTURA DE LA PANTALLA
    // Usa un `Scaffold` como contenedor principal.

    // TODO 2: BARRA DE APLICACIÓN
    // Usa una `CenterAlignedTopAppBar`.
    // - Ponle el título "Ajustes".
    // - En el `navigationIcon`, añade un `IconButton` con un icono de `ArrowBack`.
    // - El `onClick` de este icono debe llamar a la función `onNavigateBack`.

    // TODO 3: CONTENIDO DE LA PANTALLA
    // Dentro del `Scaffold`, añade una `Column` con algunos elementos de ajuste de ejemplo.
    // Puedes crear varias `Row`s con:
    // - Un `Text` descriptivo (ej. "Activar notificaciones").
    // - Un `Switch` para simular la activación/desactivación de la opción.
    // - Un `Divider()` para separar las filas.
}