package com.example.simplemovies

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.simplemovies.components.UiText
import com.example.simplemovies.model.Movie
import com.example.simplemovies.screens.movies_list.MoviesListScreenRoot
import com.example.simplemovies.screens.selected_movie.SelectedMovieScreen
import kotlinx.serialization.Serializable

sealed interface MoviesNavRoute: NavKey {
    @Serializable data object MoviesList: MoviesNavRoute
    @Serializable data class SelectedMovie(val movie: Movie) : MoviesNavRoute
}

@Composable
fun NavigationRoot(
    innerPadding: PaddingValues,
    onShowSnackbar: (UiText) -> Unit
) {
    val backStack = rememberNavBackStack(MoviesNavRoute.MoviesList)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),

        entryProvider = entryProvider {

            entry<MoviesNavRoute.MoviesList> {
                MoviesListScreenRoot(
                    modifier = Modifier.padding(innerPadding),
                    onGotoSelectedMovie = { movie ->
                        backStack.add(MoviesNavRoute.SelectedMovie(movie))
                    },
                    onShowSnackbar = { uiText ->
                        onShowSnackbar(uiText)
                    }
                )
            }

            entry<MoviesNavRoute.SelectedMovie> { args ->
                SelectedMovieScreen(
                    modifier = Modifier.padding(innerPadding),
                    movie = args.movie
                )
            }

        }
    )

}