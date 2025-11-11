package com.pmdm.baseapps.movierating

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pmdm.baseapps.movierating.data.Movie
import com.pmdm.baseapps.movierating.ui.screen.WatchlistScreen
import com.pmdm.baseapps.movierating.ui.theme.MovieRatingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieRatingTheme {
                // Estado principal que contiene la lista de películas del usuario.
                // Este estado se compartirá y modificará desde diferentes pantallas.
                val userMovies = remember {
                    mutableStateListOf(
                        Movie(1, "Dune: Part Two", "Denis Villeneuve", "", 5, "¡Increíble!"),
                        Movie(2, "Oppenheimer", "Christopher Nolan", "", 4, null),
                        Movie(3, "Barbie", "Greta Gerwig", ""),
                    )
                }

                // Estado para controlar la pestaña seleccionada en la BottomBar.
                var selectedTab by remember { mutableStateOf(0) }
                val tabs = listOf("Watchlist", "Buscar", "Perfil")

                // TODO 1: ESTRUCTURA PRINCIPAL CON SCAFFOLD Y BOTTOMBAR
                // Implementa un `Scaffold` que contenga una `NavigationBar` (la BottomBar).
                // La `NavigationBar` debe tener tres `NavigationBarItem`, uno para cada
                // elemento en la lista `tabs`.
                // - El `icon` puede ser `Videocam`, `Search` y `Person`.
                // - El `label` será el texto de la pestaña.
                // - `selected` debe ser `true` si `selectedTab == index`.
                // - El `onClick` debe actualizar el valor de `selectedTab`.

                Scaffold(
                    bottomBar = {
                        // El código de la NavigationBar va aquí...
                    }
                ) { innerPadding ->
                    // TODO 2: LÓGICA DE NAVEGACIÓN
                    // Dentro del contenido del Scaffold, usa un `when (selectedTab)`
                    // para mostrar la pantalla correcta basándote en el índice:
                    // - 0: WatchlistScreen
                    // - 1: SearchScreen
                    // - 2: ProfileScreen
                    // Recuerda pasar el `modifier = Modifier.padding(innerPadding)` a cada pantalla.

                    // Pasa las lambdas necesarias a cada pantalla para que puedan
                    // modificar el estado principal (`userMovies`).
                    when (selectedTab) {
                        0 -> WatchlistScreen(
                            movies = userMovies,
                            onMovieRated = { movie, rating, review ->
                                // Lógica para actualizar una película
                            },
                            onDeleteMovie = { movie ->
                                // Lógica para eliminar una película
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                        // Casos para SearchScreen y ProfileScreen...
                    }
                }
            }
        }
    }
}


