package com.example.simplemovies.screens.movies_list

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import coil.compose.rememberAsyncImagePainter
import com.example.simplemovies.R
import com.example.simplemovies.components.AppProgressIndicator
import com.example.simplemovies.components.UiText
import com.example.simplemovies.model.Movie

@Composable
fun MoviesListScreenRoot(
    modifier: Modifier = Modifier,
    viewModel: MoviesListViewModel = viewModel {
        MoviesListViewModel(
            repository = MoviesRepository()
        )
    },

    onGotoSelectedMovie: (Movie) -> Unit,
    onShowSnackbar: (UiText) -> Unit,
) {
    LaunchedEffect(Unit) {
        viewModel.effectChannel.collect {
            when (it) {
                is MoviesListSideEffect.GotoMovieDetailsScreen -> { onGotoSelectedMovie(it.movie) }
                is MoviesListSideEffect.ShowErrorMessage -> { onShowSnackbar(it.message) }
            }
        }
    }

    MoviesListScreen(
        uiState = viewModel.uiState,
        onIntent = viewModel::processIntent,
        modifier = modifier
    )

    if (viewModel.uiState.isLoading) {
        AppProgressIndicator()
    }
}

@Composable
private fun MoviesListScreen(
    uiState: MoviesListUiState,
    onIntent: (MoviesListEvent) -> Unit,
    modifier: Modifier = Modifier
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
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        onIntent(MoviesListEvent.LoadMovies)
                    },
                    enabled = !uiState.isLoading || uiState.movies.isEmpty(),
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Text(text = stringResource(R.string.load_movies))
                }

                Button(
                    onClick = {
                        onIntent(MoviesListEvent.ClearMovies)
                    },
                    enabled = uiState.movies.isNotEmpty(),
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Text(text = stringResource(R.string.clear_movies))
                }
            }

            Text(
                text = stringResource(R.string.movies_list),
            )

            LazyColumn() {
                items(
                    items = uiState.movies,
                    key = { it.id }
                ) { movie ->
                    MovieItem(movie = movie) {
                        onIntent(MoviesListEvent.GotoMovieDetailsScreen(it))
                    }
                }
            }
        }
    }
}

@Composable
private fun MovieItem(
    movie: Movie,
    onItemClick: (Movie) -> Unit
) {
    Row (
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 2.dp)
            .clickable {
                onItemClick(movie)
            }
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

private val mockState = MoviesListUiState(
    isLoading = false,
    movies = listOf(
        Movie(id = 1, title = "Movie 1", category = "Adventure", img = "https://image.tmdb.org/t/p/w200/9Rj8l6gElLpRL7Kj17iZhrT5Zuw.jpg"),
        Movie(id = 2, title = "Movie 2", category = "Sci Fi",    img = "https://image.tmdb.org/t/p/w200/wigZBAmNrIhxp2FNGOROUAeHvdh.jpg"),
        Movie(id = 3, title = "Movie 3", category = "drama",     img = "https://image.tmdb.org/t/p/w200/bvYjhsbxOBwpm8xLE5BhdA3a8CZ.jpg"),
    )
)

@Preview
@Composable
private fun MoviesListScreenPreview() {
    MoviesListScreen(
        uiState = mockState,
        onIntent = {},
    )
}