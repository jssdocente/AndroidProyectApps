package com.pmdm.baseapps.movierating.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.pmdm.baseapps.movierating.data.Movie

@Composable
fun SearchScreen(
    onAddMovie: (Movie) -> Unit,
    modifier: Modifier = Modifier
) {
    // Lista de resultados de búsqueda simulada.
    val searchResults = listOf(
        Movie(4, "The Lord of the Rings", "Peter Jackson", ""),
        Movie(5, "Pulp Fiction", "Quentin Tarantino", ""),
        Movie(6, "Forrest Gump", "Robert Zemeckis", "")
    )

    // TODO 1: ESTRUCTURA Y BARRA DE BÚSQUEDA
    // Usa un `Scaffold` y el patrón de `SearchableTopAppBar` que ya creaste.
    // El título cuando no se busca puede ser "Buscar Película".

    // TODO 2: MOSTRAR RESULTADOS
    // En el contenido del `Scaffold`, usa una `LazyColumn`.
    // Muestra los `searchResults` solo si el texto de búsqueda no está vacío.
    // Cada resultado debe ser una `Row` con:
    // - El título de la película.
    // - Un `Button` o `IconButton` con el texto "Añadir" que llame a `onAddMovie`
    //   pasando la película correspondiente.
}