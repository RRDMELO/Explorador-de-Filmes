package dev.RRM.desafioexploradordefilmes.ui.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.RRM.desafioexploradordefilmes.data.model.Movie

@Composable
fun MovieList(
    modifier: Modifier = Modifier,
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit,
    isLoading: Boolean = false,
    onLoadNextPage: (() -> Unit)? = null,
    favoriteMovies: List<Movie>? = null,
    onFavoriteClick: ((Movie) -> Unit)? = null
) {
    val gridState = rememberLazyGridState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        state = gridState,
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            movies,
            key = { movie -> movie.id }
        ) { movie ->
            val isFav = favoriteMovies?.any { it.id == movie.id } ?: false
            MovieGridCard(
                movie = movie,
                onMovieClick = {
                    onMovieClick(movie.id)
                },
                isFavorite = isFav,
                onFavoriteClick = {
                    onFavoriteClick?.invoke(movie)
                }
            )
        }

        if (isLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }

    if (onLoadNextPage != null) {
        LaunchedEffect(gridState) {
            snapshotFlow {
                gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
            }.collect { lastVisibleItemIndex ->
                if (lastVisibleItemIndex != null && lastVisibleItemIndex >= movies.size - 5 && !isLoading) {
                    onLoadNextPage()
                }
            }
        }
    }
}