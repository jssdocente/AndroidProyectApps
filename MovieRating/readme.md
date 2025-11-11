# Proyecto: MovieRatring - Integración Avanzada de Componentes

¡Felicidades por completar el primer proyecto! Ahora que dominas los componentes de forma individual, es hora de dar el siguiente paso y construir una aplicación más dinámica y con una arquitectura más realista.

Bienvenido/a a **Ciné-Rate**, una aplicación para buscar, guardar y valorar películas.

## 🎯 El Objetivo

El objetivo de este proyecto es construir una aplicación multi-pantalla controlada por una barra de navegación inferior (`BottomBar`). Aprenderás cómo diferentes pantallas pueden compartir y modificar un estado centralizado y cómo construir diálogos más complejos y personalizados.

Este proyecto sigue la misma metodología de "rellenar los huecos". El esqueleto está listo, y tu misión es dar vida a la aplicación completando los `// TODO:`.

## 🚀 ¿Qué hay de Nuevo en este Desafío?

Este proyecto introduce varios conceptos clave que te acercarán al desarrollo de aplicaciones del mundo real:

1.  **Navegación Principal con `NavigationBar`**: Implementarás una barra de navegación inferior para moverte entre las tres secciones principales de la aplicación.
2.  **Estado Compartido (`State Hoisting`)**: El concepto más importante de este proyecto. La lista de películas del usuario (`userMovies`) se definirá en `MainActivity` y se pasará a las diferentes pantallas. Aprenderás cómo una pantalla puede modificar un estado que afecta a otra.
3.  **Diálogos Personalizados y Complejos**: Construirás un diálogo de valoración que no es solo un campo de texto, sino que incluye un sistema de puntuación por estrellas y múltiples entradas.
4.  **Interacción entre Pantallas**: Verás cómo al añadir una película en la pantalla "Buscar", esta aparecerá automáticamente en la "Watchlist", gracias al estado compartido.
5.  **Combinación de Patrones de `AppBar`**: Usarás la `AppBar` adecuada para cada contexto: una `LargeTopAppBar` para contenido dinámico, una `SearchableTopAppBar` para la búsqueda y una `CenterAlignedTopAppBar` para una pantalla estática.

## 🎬 Funcionalidades de la Aplicación

La aplicación final tendrá la siguiente estructura y funcionalidades:

*   **Navegación Principal (en `MainActivity`)**:
    *   Una `NavigationBar` en la parte inferior con tres pestañas: "Watchlist", "Buscar" y "Perfil".

*   **Pantalla "Mi Watchlist" (`WatchlistScreen`)**:
    *   Muestra una lista de las películas que el usuario ha guardado.
    *   Tiene una `LargeTopAppBar` que se colapsa al hacer scroll.
    *   Permite eliminar una película (con un diálogo de confirmación).
    *   Permite valorar una película abriendo un diálogo personalizado.

*   **Pantalla "Buscar" (`SearchScreen`)**:
    *   Presenta una `SearchableTopAppBar` para buscar películas.
    *   Muestra una lista de resultados simulados.
    *   Permite añadir una película de los resultados a la watchlist del usuario.

*   **Pantalla "Perfil" (`ProfileScreen`)**:
    *   Una pantalla estática con una `CenterAlignedTopAppBar`.
    *   Muestra información de perfil o estadísticas simuladas.

## 📋 Tu Misión

Tu tarea es navegar por el código y completar todas las instrucciones marcadas con `// TODO:`. Los ficheros principales en los que trabajarás son:

1.  **`MainActivity.kt`**: Aquí configurarás la estructura principal con el `Scaffold`, la `NavigationBar` y la lógica de navegación `when`.
2.  **`ui/screens/WatchlistScreen.kt`**: El corazón de la app. Implementarás la lista, la AppBar colapsable y el complejo diálogo de valoración.
3.  **`ui/screens/SearchScreen.kt`**: Implementarás la barra de búsqueda y la lógica para añadir películas.
4.  **`ui/screens/ProfileScreen.kt`**: Un ejercicio más sencillo para completar la estructura de la app.

## 💡 Consejos y Desafíos Clave

*   **El Estado es el Rey (`State Hoisting`)**: Fíjate en que la lista `userMovies` vive en `MainActivity`. Esta es la "única fuente de la verdad". Las pantallas secundarias reciben esta lista y unas funciones (lambdas) para notificar a `MainActivity` cuando debe realizar cambios. Este es un patrón fundamental en Compose.
*   **Comunicación con Lambdas**: ¿Cómo notifica la `SearchScreen` a `MainActivity` que se debe añadir una película? A través de la función `onAddMovie` que le pasas como parámetro. Entender este flujo es crucial.
*   **El Diálogo de Valoración es el Gran Reto**: Este diálogo es más complejo. Necesitarás un estado para la puntuación de estrellas seleccionada y otro para el texto de la reseña. ¡Piensa en cómo puedes construir el selector de estrellas usando una `Row` y varios `IconButton`!
*   **El Flujo de Datos**: Visualiza el ciclo completo:
    1.  El usuario añade una película en `SearchScreen`.
    2.  Se llama a la lambda `onAddMovie`.
    3.  El código dentro de la lambda en `MainActivity` modifica la lista `userMovies`.
    4.  Como `WatchlistScreen` está observando esa lista, se recompone automáticamente para mostrar la nueva película. ¡Magia reactiva!

Este proyecto es un salto significativo. Al completarlo, no solo habrás demostrado tu dominio de los componentes de Material 3, sino también tu comprensión de la arquitectura de estado y la navegación en Jetpack Compose.

¡A por ello