package com.example.simplemovies.screens.movies_list

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplemovies.R
import com.example.simplemovies.components.UiText
import com.example.simplemovies.model.Movie
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

data class MoviesListUiState(
    val isLoading: Boolean = false,
    val movies: List<Movie> = listOf()
)

sealed class MoviesListEvent {
    data object LoadMovies: MoviesListEvent()
    data object ClearMovies: MoviesListEvent()

    data class GotoMovieDetailsScreen(val movie: Movie): MoviesListEvent()
}

sealed class MoviesListSideEffect {
    data class GotoMovieDetailsScreen(val movie: Movie): MoviesListSideEffect()
    data class ShowErrorMessage(val message: UiText): MoviesListSideEffect()
}

@Stable
class MoviesListViewModel(
    private val repository: MoviesRepository
): ViewModel() {

    var uiState by mutableStateOf(MoviesListUiState())
        private set

    private val _effectChannel = Channel<MoviesListSideEffect>()
    val effectChannel = _effectChannel.receiveAsFlow()


    fun processIntent(event: MoviesListEvent) {
        when (event) {
            is MoviesListEvent.LoadMovies -> loadMovies()
            is MoviesListEvent.ClearMovies -> clearMovies()
            is MoviesListEvent.GotoMovieDetailsScreen -> gotoSelectedMovie(event.movie)
        }
    }

    private fun loadMovies() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)

            val movies = repository.getMovies()
            uiState = uiState.copy(movies = movies ?: emptyList(), isLoading = false)

            if (movies == null) {
                showErrorMessage()
            }
        }
    }

    private fun clearMovies() {
        uiState = uiState.copy(movies = listOf())
    }

    private fun gotoSelectedMovie(movie: Movie) {
        viewModelScope.launch {
            _effectChannel.send(MoviesListSideEffect.GotoMovieDetailsScreen(movie))
        }
    }

    private fun showErrorMessage() {
        viewModelScope.launch {
            _effectChannel.send(MoviesListSideEffect.ShowErrorMessage(UiText.StringResourceId(R.string.error_message_no_network)))
        }
    }
}
