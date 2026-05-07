package dev.RRM.desafioexploradordefilmes.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.StateFlow
import dev.RRM.desafioexploradordefilmes.data.model.Movie

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    viewModel: MoviesViewModel,
    onMovieClick: (Int)->Unit,
    favoriteMovies: StateFlow<List<Movie>>? = null,
    onFavoriteClick: ((Movie) -> Unit)? = null
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchResultsState by viewModel.searchResultsState.collectAsState()
    val favorites = if (favoriteMovies != null) {
        favoriteMovies.collectAsState().value
    } else {
        emptyList()
    }
    val keyboardController = LocalSoftwareKeyboardController.current

    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text("Buscar Filmes")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ){innerPadding ->
        Column (modifier = Modifier.padding(innerPadding).fillMaxSize()){
            TextField(
                value = searchQuery,
                onValueChange = viewModel::onSearchQueryChanged,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                label = {Text("Digite o nome do filme...")},
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                )
            )

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                when(val state = searchResultsState){
                    is UiState.Loading -> {
                        CircularProgressIndicator()
                    }
                    is UiState.Success ->{
                        if (state.data.isEmpty()){
                            if(searchQuery.isNotBlank()){
                                Text("Nenhum resultado encontrado para sua busca")
                            } else {
                                Text("Digite um filme para buscar")
                            }
                        } else{
                            keyboardController?.hide()
                            MovieList(
                                modifier = Modifier.fillMaxSize(),
                                movies = state.data,
                                onMovieClick = onMovieClick,
                                favoriteMovies = favorites,
                                onFavoriteClick = onFavoriteClick
                            )
                        }
                    }
                    is UiState.Error ->{
                        ErrorView(message = state.message, onRetry = {})
                    }
                    null ->{}
                }
            }
        }
    }
}





