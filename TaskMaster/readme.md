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

## 📋 Tus Tareas

Abre el proyecto en Android Studio y sigue las instrucciones marcadas con `// TODO:` en los siguientes ficheros:

1.  **`ui/screens/HomeScreen.kt`**: Este es el fichero principal donde realizarás la mayor parte del trabajo. Aquí implementarás la lista de tareas, las acciones y los diálogos.

2.  **`ui/screens/SettingsScreen.kt`**: Un ejercicio más sencillo para construir una pantalla de ajustes estática, practicar con otro tipo de `AppBar` y el `navigationIcon`.

El fichero `MainActivity.kt` ya está configurado para manejar la "navegación" entre estas dos pantallas, así que no necesitas preocuparte por ello.

## ¿Cómo se debería ver el resultado?

![TaskMaster](_res/PreviewResult.gif)

## 💡 Consejos para el Éxito

*   **Revisa los ejemplos anteriores:** La solución para casi todos los `// TODO:` se encuentra en las pantallas de ejemplo que hemos construido juntos. Si no recuerdas cómo implementar un diálogo o un `scrollBehavior`, ¡vuelve a revisar ese código!
*   **Ve paso a paso:** No intentes hacerlo todo a la vez. Sigue el orden de los `// TODO:`, desde el 1 hasta el 6. Implementa una funcionalidad, pruébala y, cuando funcione, pasa a la siguiente.
*   **Piensa en el estado:** Antes de escribir código, pregúntate: "¿Qué información necesita esta pantalla para funcionar? ¿Qué estados necesito para controlar los diálogos? ¿Dónde deben vivir esos estados?".
*   **¡Experimenta!** ¿Prefieres una `MediumTopAppBar` en lugar de una `Large`? ¿Quieres usar un `OutlinedButton` en el diálogo en lugar de un `TextButton`? ¡Adelante! Este es tu proyecto para aprender y explorar.

¡Mucha suerte y a programar