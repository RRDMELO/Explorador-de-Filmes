package dev.RRM.desafioexploradordefilmes.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.RRM.desafioexploradordefilmes.data.model.Movie
import dev.RRM.desafioexploradordefilmes.ui.theme.DesafioExploradorDeFilmesTheme
import kotlinx.coroutines.flow.StateFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieScreen(
    viewModel: MoviesViewModel,
    onMovieClick: (Int)->Unit,
    favoriteMovies: StateFlow<List<Movie>>? = null,
    onFavoriteClick: ((Movie) -> Unit)? = null
) {
    val popularMovies by viewModel.popularMovies.collectAsState()
    val isPopularLoading by viewModel.isPopularLoading.collectAsState()
    val listError by viewModel.listError.collectAsState()
    val favorites = if (favoriteMovies != null) {
        favoriteMovies.collectAsState().value
    } else {
        emptyList()
    }

    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text("Populares")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ){innerPadding ->
        Column (modifier = Modifier.padding(innerPadding).fillMaxSize()){
            val isPopularListEmpty = popularMovies.isEmpty()

            if (listError != null && isPopularListEmpty) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    ErrorView(message = listError!!, onRetry = viewModel::onRetryClicked)
                }
            } else {
                if (isPopularLoading && isPopularListEmpty) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                } else {
                    MovieList(
                        modifier = Modifier.fillMaxSize(),
                        movies = popularMovies,
                        isLoading = isPopularLoading,
                        onLoadNextPage = viewModel::loadNextPopularPage,
                        onMovieClick = onMovieClick,
                        favoriteMovies =favorites,
                        onFavoriteClick = onFavoriteClick
                    )
                }
            }
        }

    }
}



@Composable
fun SearchResultContent(state: UiState<List<Movie>>, onMovieClick: (Int) -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        when(state){
            is UiState.Loading -> {
                CircularProgressIndicator()
            }
            is UiState.Success->{
                if (state.data.isEmpty()){
                    Text("Nenhum resultado encontrado para sua busca")
                } else{
                    MovieList(movies = state.data, onMovieClick = onMovieClick)
                }
            }
            is UiState.Error ->{
                ErrorView(message = state.message, onRetry = {})
            }
            null ->{}
        }
    }
}

@Composable
fun ErrorView(message: String, onRetry: () -> Unit) {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = message, color = MaterialTheme.colorScheme.error)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onRetry){
            Text("Tentar Novamente")
        }
    }
}

@Composable
fun SearchBarMovies(query: String, onQueryChanged: (String) -> Unit){
    TextField(
        value = query,
        onValueChange = onQueryChanged,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        label = {Text("Pesquisar por filmes...")},
        singleLine =  true,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = MaterialTheme.colorScheme.primary,
            cursorColor = MaterialTheme.colorScheme.primary
        )
    )

}

// ============= PREVIEWS =============

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewSearchBarMovies() {
    DesafioExploradorDeFilmesTheme {
        SearchBarMovies(query = "Teste", onQueryChanged = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewErrorView() {
    DesafioExploradorDeFilmesTheme {
        ErrorView(message = "Falha ao carregar os dados. Verifique sua conexão.", onRetry = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSearchResultContentLoading() {
    DesafioExploradorDeFilmesTheme {
        SearchResultContent(state = UiState.Loading, onMovieClick = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSearchResultContentEmpty() {
    DesafioExploradorDeFilmesTheme {
        SearchResultContent(state = UiState.Success(emptyList()), onMovieClick = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSearchResultContentError() {
    DesafioExploradorDeFilmesTheme {
        SearchResultContent(state = UiState.Error("Erro na busca"), onMovieClick = {})
    }
}
