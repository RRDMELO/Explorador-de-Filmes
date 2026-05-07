package dev.RRM.desafioexploradordefilmes.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.StateFlow
import dev.RRM.desafioexploradordefilmes.data.model.Movie


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    viewModel: MoviesViewModel,
    onMovieClick: (Int)->Unit,
    onFavoriteClick: ((Movie) -> Unit)? = null
) {
    val favoriteMovies by viewModel.favoriteMovies.collectAsState()

    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text("Meus Favoritos")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ){innerPadding ->
        Column (modifier = Modifier.padding(innerPadding).fillMaxSize()){
            if (favoriteMovies.isEmpty()){
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                    Text("Nenhum filme marcado como favorito", modifier = Modifier.padding(16.dp))
                }
            } else {
                MovieList(
                    modifier = Modifier.fillMaxSize(),
                    movies = favoriteMovies,
                    onMovieClick = onMovieClick,
                    favoriteMovies = favoriteMovies,
                    onFavoriteClick = onFavoriteClick
                )
            }
        }
    }
}




