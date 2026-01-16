# Proyecto Práctico: TaskMaster

¡Bienvenido/a al proyecto práctico final! Es hora de poner a prueba todo lo que has aprendido sobre los componentes de Material Design 3 en Jetpack Compose. En este proyecto, no crearás componentes de forma aislada, sino que los combinarás para construir una aplicación funcional y coherente.

## 🎯 El Objetivo

El objetivo es desarrollar **TaskMaster**, una pequeña pero completa aplicación de gestión de tareas. La aplicación tendrá dos pantallas principales: una para ver y gestionar la lista de tareas y otra para los ajustes.

Este proyecto está diseñado como un **ejercicio de "rellenar los huecos"**. Te proporcionamos un esqueleto de la aplicación con comentarios `// TODO:` que te guiarán paso a paso. Tu misión es implementar la lógica y los componentes necesarios para que la aplicación cobre vida.

## 🚀 ¿Qué Vas a Practicar?

Este proyecto te obligará a usar y combinar todos los componentes que hemos estudiado:

1.  **`Scaffold`**: Para estructurar las dos pantallas de la aplicación.
2.  **`AppBars`**:
    *   Usarás una `LargeTopAppBar` (o `Medium`) que reaccione al scroll en la pantalla principal.
    *   Implementarás una `CenterAlignedTopAppBar` para la pantalla de ajustes.
3.  **`Buttons`**:
    *   Añadirás un `FloatingActionButton` (FAB) para crear nuevas tareas.
    *   Usarás `IconButton` para las acciones de "Ajustes" y "Eliminar".
    *   Implementarás `TextButton` dentro de los diálogos.
4.  **`Dialogs`**:
    *   Crearás un **diálogo de entrada de datos** para añadir nuevas tareas.
    *   Implementarás un **diálogo de confirmación** para evitar la eliminación accidental de tareas.
5.  **Gestión de Estado**: El corazón del proyecto. Deberás gestionar estados para:
    *   Controlar la visibilidad de los diálogos.
    *   Almacenar el texto de los campos de entrada.
    *   Saber qué tarea se va a eliminar.
    *   Mantener la lista de tareas actualizada (añadir, eliminar, marcar como completada).
6.  **Listas**: Usarás `LazyColumn` para mostrar la lista de tareas de manera eficiente.

## 📋 Hoja de Ruta del Proyecto

Este proyecto se divide en tres fases fundamentales para entender la evolución de una aplicación Android:

### Fase 1: Interfaz de usuario sin separar componentes
En esta fase inicial, la interfaz de usuario se construye de forma monolítica. Todos los elementos visuales (items de lista, diálogos, etc.) se definen directamente dentro de la función principal de la pantalla. Es útil para prototipado rápido pero difícil de mantener.

### Fase 2: Separando los componentes en Composables
Una vez definida la estructura básica, el siguiente paso es la refactorización. Se extraen elementos repetitivos o complejos a sub-composables independientes. Esto mejora drásticamente la legibilidad y permite la reutilización de código.

**Componentes a extraer:**
*   **En `HomeScreen`:**
    *   `TaskItem`: Para representar cada fila de la lista de tareas.
    *   `AddTaskDialog`: Diálogo para la creación de nuevas tareas.
    *   `DeleteConfirmationDialog`: Diálogo para confirmar la eliminación de una tarea.
*   **En `SettingsScreen`:**
    *   `SettingItem`: Un componente genérico para cada fila de ajuste (Notificaciones, Modo Oscuro, etc.).

### Fase 3: Migración a ViewModel en HomeScreen (Arquitectura MVVM)
Con la UI organizada, el paso profesional definitivo es mover la lógica de negocio y la gestión del estado a un `ViewModel`. Esto permite separar la "apariencia" (UI) de la "lógica de funcionamiento" (Estado).

#### Pasos para la Fase 3:
1. **Agregar dependencias**: Asegurarse de tener las librerías de ViewModel para Compose añadidas en los ficheros `libs.versions.toml` y `build.gradle.kts`.
2. **Crear el ViewModel**: Crear la clase `TaskVM` en el paquete `ui.vm` para centralizar la lógica de negocio.
3. **Definir el Estado Único**: Unificar todas las variables de estado (lista de tareas, visibilidad de diálogos, etc.) en una sola clase de datos (ej. `HomeUiState`).
4. **Encapsular el estado en el VM**: Utilizar `StateFlow` dentro del `TaskVM` para gestionar y exponer el estado de forma segura.
5. **Vincular la Interfaz al VM**: Modificar `HomeScreen.kt` para que observe el estado del ViewModel y reaccione a los cambios (recomposición), además de delegar los eventos de usuario (clicks) al mismo.

**Puntos a realizar en la (Fase 3):**

```kotlin
// En TaskViewModel.kt:
// TODO: Implementar onAddClick para mostrar el diálogo de añadir
// TODO: Implementar onConfirmAdd para añadir la tarea a la lista y cerrar el diálogo
// TODO: Implementar onToggleCompleted para actualizar el estado de una tarea
// TODO: Implementar onDeleteClick para mostrar el diálogo de confirmación
// TODO: Implementar onConfirmDelete para eliminar la tarea de la lista

// En HomeScreen.kt:
// TODO: Sustituir los estados locales (remember) por la observación del uiState del ViewModel
// TODO: Vincular las acciones de la UI con los métodos del ViewModel
```

### Fase 4: ViewModel y Estado en SettingsScreen
Para completar la arquitectura de la aplicación, aplicaremos los mismos principios de la Fase 3 a la pantalla de ajustes.

#### Pasos para la Fase 4:
1. **Crear el ViewModel**: Crear la clase `SettingsVM` para gestionar las preferencias del usuario.
2. **Definir el Estado**: Crear una clase `SettingsUiState` que contenga los valores de los ajustes (Notificaciones, Modo Oscuro, Sincronización).
3. **Encapsular el estado**: Gestionar el estado en el `SettingsVM` utilizando `StateFlow`.
4. **Vincular la Interfaz**: Modificar `SettingsScreen.kt` para que consuma el estado del `SettingsVM` y notifique los cambios de cada switch.

**Puntos a realizar en la (Fase 4):**

```kotlin
// En SettingsVM.kt:
// TODO: Definir el estado inicial de los ajustes
// TODO: Implementar los métodos para actualizar cada ajuste individualmente

// En SettingsScreen.kt:
// TODO: Obtener el estado desde SettingsVM
// TODO: Sustituir los remember locales por el estado del ViewModel
// TODO: Llamar a los métodos del ViewModel cuando cambie el estado de un Switch
```

Recursos:
* [Capa de datos UI](https://developer.android.com/topic/architecture/ui-layer)
* Video youtube. [Introducción a la arquitectura ViewModel](https://youtu.be/M5wcl1khohk?list=PLgqNF1r2jtYwfw2AsRY-xDi1ZfNaE8vg6)
* 
---

## ¿Cómo se debería ver el resultado?

![TaskMaster](_res/PreviewResult.gif)

## 💡 Consejos para el Éxito

*   **Revisa los ejemplos anteriores:** La solución para casi todos los `// TODO:` se encuentra en las pantallas de ejemplo que hemos construido juntos. Si no recuerdas cómo implementar un diálogo o un `scrollBehavior`, ¡vuelve a revisar ese código!
*   **Ve paso a paso:** No intentes hacerlo todo a la vez. Sigue el orden de los `// TODO:`, desde el 1 hasta el 6. Implementa una funcionalidad, pruébala y, cuando funcione, pasa a la siguiente.
*   **Piensa en el estado:** Antes de escribir código, pregúntate: "¿Qué información necesita esta pantalla para funcionar? ¿Qué estados necesito para controlar los diálogos? ¿Dónde deben vivir esos estados?".
*   **¡Experimenta!** ¿Prefieres una `MediumTopAppBar` en lugar de una `Large`? ¿Quieres usar un `OutlinedButton` en el diálogo en lugar de un `TextButton`? ¡Adelante! Este es tu proyecto para aprender y explorar.

¡Mucha suerte y a programar