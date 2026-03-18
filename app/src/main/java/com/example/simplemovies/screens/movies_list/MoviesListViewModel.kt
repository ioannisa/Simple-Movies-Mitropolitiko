package com.example.simplemovies.screens.movies_list

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplemovies.model.Movie
import kotlinx.coroutines.launch

@Stable
class MoviesListViewModel(
    val repository: MoviesRepository
): ViewModel() {

    var isLoading by  mutableStateOf(false)
        private set

    var movies by mutableStateOf<List<Movie>>(listOf())
        private set

    fun loadMovies() {
        viewModelScope.launch {
            isLoading = true
            movies = repository.getMovies()
            isLoading = false
        }
    }
}