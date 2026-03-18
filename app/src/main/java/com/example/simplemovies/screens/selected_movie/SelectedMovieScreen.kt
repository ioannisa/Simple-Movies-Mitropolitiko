package com.example.simplemovies.screens.selected_movie

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.simplemovies.model.Movie

@Composable
fun SelectedMovieScreen(
    movie: Movie,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Text(text = movie.title)
        Text(text = movie.category)
    }
}