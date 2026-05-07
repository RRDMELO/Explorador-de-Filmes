package dev.RRM.desafioexploradordefilmes.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import dev.RRM.desafioexploradordefilmes.ui.details.DetailScreen
import dev.RRM.desafioexploradordefilmes.ui.theme.DesafioExploradorDeFilmesTheme

class MainActivity : ComponentActivity() {
    private val moviesViewModel: MoviesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DesafioExploradorDeFilmesTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    val navController = rememberNavController()
                    val currentBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = currentBackStackEntry?.destination?.route

                    Scaffold(
                        bottomBar = {
                            BottomNavigationBar(
                                currentRoute = currentRoute,
                                onTabSelected = { route ->
                                    navController.navigate(route) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    ) { paddingValues ->
                        NavHost(
                            navController = navController,
                            startDestination = "populares",
                            modifier = Modifier.fillMaxSize()
                        ){
                            composable("populares"){
                                MovieScreen(
                                    viewModel = moviesViewModel,
                                    favoriteMovies = moviesViewModel.favoriteMovies,
                                    onFavoriteClick = { movie -> moviesViewModel.toggleFavorite(movie) },
                                    onMovieClick = { movieId ->
                                        navController.navigate("movie_detail/$movieId")
                                    }
                                )
                            }
                            composable("buscar"){
                                SearchScreen(
                                    viewModel = moviesViewModel,
                                    favoriteMovies = moviesViewModel.favoriteMovies,
                                    onFavoriteClick = { movie -> moviesViewModel.toggleFavorite(movie) },
                                    onMovieClick = { movieId ->
                                        navController.navigate("movie_detail/$movieId")
                                    }
                                )
                            }
                            composable("favoritos"){
                                FavoritesScreen(
                                    viewModel = moviesViewModel,
                                    onFavoriteClick = { movie -> moviesViewModel.toggleFavorite(movie) },
                                    onMovieClick = { movieId ->
                                        navController.navigate("movie_detail/$movieId")
                                    }
                                )
                            }
                            composable("movie_detail/{movieId}"){backStackEntry->
                                val movieId = backStackEntry.arguments?.getString("movieId")?.toIntOrNull()
                                if (movieId!=null){
                                    DetailScreen(viewModel = moviesViewModel, movieId = movieId, onNavigateUp = {
                                        navController.navigateUp()
                                    })
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    currentRoute: String?,
    onTabSelected: (String) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Populares") },
            label = { Text("Populares") },
            selected = currentRoute == "populares",
            onClick = { onTabSelected("populares") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            label = { Text("Buscar") },
            selected = currentRoute == "buscar",
            onClick = { onTabSelected("buscar") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
            label = { Text("Favoritos") },
            selected = currentRoute == "favoritos",
            onClick = { onTabSelected("favoritos") }
        )
    }
}