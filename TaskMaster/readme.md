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

Este proyecto se divide en dos fases fundamentales para entender la evolución de una aplicación Android:

### Fase 1: Estado Local y UI (Estado Actual)
En esta fase, la aplicación gestiona todo su estado (lista de tareas, visibilidad de diálogos, etc.) directamente en la pantalla `HomeScreen.kt` utilizando `remember` y `mutableStateOf`. Es la forma más sencilla de empezar, pero difícil de mantener a medida que la app crece.

**Objetivo:** Completar la interfaz de usuario y la lógica básica dentro de los ficheros actuales.

---

### Fase 2: Migración a ViewModel (Arquitectura MVVM)
Una vez que la aplicación funcione con estado local, el siguiente paso profesional es mover esa lógica a un `ViewModel`. Esto permite separar la "apariencia" (UI) de la "lógica de negocio" (Estado).

#### Pasos para la Fase 2:
1. **Definir el Estado**: Crear un `HomeUiState` que contenga toda la información que la pantalla necesita.
2. **Implementar el ViewModel**: Crear `TaskViewModel.kt` y mover allí las funciones de añadir, borrar y marcar como completada.
3. **Conectar la UI**: Modificar `HomeScreen.kt` para que observe el `uiState` del ViewModel y le notifique los eventos (clicks).

**Puntos a realizar en la (Fase 2):**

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