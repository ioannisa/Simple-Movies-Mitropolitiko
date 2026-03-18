package com.example.simplemovies.screens.movies_list

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import coil.compose.rememberAsyncImagePainter
import com.example.simplemovies.components.AppProgressIndicator
import com.example.simplemovies.model.Movie

@Composable
fun MoviesListScreen(
    modifier: Modifier = Modifier,
    viewModel: MoviesListViewModel = viewModel(
        factory = viewModelFactory {
            initializer {
                MoviesListViewModel(
                    repository = MoviesRepository()
                )
            }
        }
    )
) {
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Top
        ) {
            Button(
                onClick = {
                    viewModel.loadMovies()
                },
                enabled = !viewModel.isLoading,
                modifier = Modifier.align(Alignment.Start).padding(bottom = 16.dp)
            ) {
                Text(text = "Load Movies")
            }

            Text(
                text = "Movies List",
            )

            LazyColumn() {
                items(
                    items = viewModel.movies,
                    key = { it.id }
                ) { movie ->
                    MovieItem(movie = movie)
                }
            }
        }
    }

    if (viewModel.isLoading) {
        AppProgressIndicator()
    }
}

@Composable
private fun MovieItem(movie: Movie) {
    Row (
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 2.dp)
    ) {

        Image(
            painter = rememberAsyncImagePainter(model = movie.img),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .padding(end = 8.dp)
                .size(100.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = movie.title,
                modifier = Modifier,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                text = movie.category,
                modifier = Modifier,
                fontWeight = FontWeight.Normal,
                fontSize = 18.sp
            )
        }
    }
}