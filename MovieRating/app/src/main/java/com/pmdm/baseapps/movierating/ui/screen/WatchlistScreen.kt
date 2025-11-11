package com.pmdm.baseapps.movierating.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.pmdm.baseapps.movierating.data.Movie

@Composable
fun WatchlistScreen(
    movies: List<Movie>,
    onMovieRated: (Movie, Int, String) -> Unit,
    onDeleteMovie: (Movie) -> Unit,
    modifier: Modifier = Modifier
) {
    // TODO 1: APPBAR COLAPSABLE
    // Usa un `Scaffold` con una `LargeTopAppBar` y su `scrollBehavior`
    // para mostrar el título "Mi Watchlist".

    // TODO 2: LISTA DE PELÍCULAS
    // Dentro del `Scaffold`, muestra la lista de `movies` usando una `LazyColumn`.
    // Cada item de la lista debe ser un `Card` o una `Row` que muestre:
    // - El título y el director de la película.
    // - El rating del usuario si existe (`movie.userRating`).
    // - Un `IconButton` para eliminar la película (`onDeleteMovie`).
    // - Haz que toda la fila sea clicable para abrir el diálogo de valoración.

    // TODO 3: DIÁLOGO DE VALORACIÓN (EL GRAN DESAFÍO)
    // - Al pulsar en una película, muestra un `AlertDialog` personalizado.
    // - Este diálogo debe contener:
    //   a) Un título con el nombre de la película.
    //   b) Un componente para seleccionar estrellas (puedes usar una `Row` de 5 `IconButton`
    //      con un icono de estrella). El estado de las estrellas seleccionadas debe gestionarse.
    //   c) Un `OutlinedTextField` para escribir una breve reseña (`userReview`).
    //   d) Un botón "Guardar" que llame a `onMovieRated` con los nuevos datos y cierre el diálogo.
    //   e) Un botón "Cancelar".

    // TODO 4: DIÁLOGO DE CONFIRMACIÓN DE BORRADO
    // - Al pulsar el icono de eliminar, muestra un `BasicAlertDialog` que pida
    //   confirmación antes de llamar a `onDeleteMovie`.
}