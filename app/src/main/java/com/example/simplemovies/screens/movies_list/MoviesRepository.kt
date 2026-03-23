package com.example.simplemovies.screens.movies_list

import com.example.simplemovies.model.Movie
import kotlinx.coroutines.delay
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

class MoviesRepository {
    private val baseImgUrl = "https://image.tmdb.org/t/p/w200"

    suspend fun getMovies(): List<Movie>? {
        delay(1.seconds)

        // simulate network error with 30% chance
        val isSuccess = Random.nextDouble() < 0.7

        return if (isSuccess) {
            getMockMovies()
        } else {
            null
        }
    }

    private fun getMockMovies(): List<Movie> {
        val baseImgUrl = "https://image.tmdb.org/t/p/w200"

        return listOf(
            Movie(id = 1, title = "Movie 1", category = "Adventure", img = "$baseImgUrl/9Rj8l6gElLpRL7Kj17iZhrT5Zuw.jpg"),
            Movie(id = 2, title = "Movie 2", category = "Sci Fi",    img = "$baseImgUrl/wigZBAmNrIhxp2FNGOROUAeHvdh.jpg"),
            Movie(id = 3, title = "Movie 3", category = "drama",     img = "$baseImgUrl/bvYjhsbxOBwpm8xLE5BhdA3a8CZ.jpg"),
            Movie(id = 11, title = "Movie 11", category = "Adventure", img = "$baseImgUrl/9Rj8l6gElLpRL7Kj17iZhrT5Zuw.jpg"),
            Movie(id = 12, title = "Movie 12", category = "Sci Fi",    img = "$baseImgUrl/wigZBAmNrIhxp2FNGOROUAeHvdh.jpg"),
            Movie(id = 13, title = "Movie 13", category = "drama",     img = "$baseImgUrl/bvYjhsbxOBwpm8xLE5BhdA3a8CZ.jpg"),
            Movie(id = 21, title = "Movie 21", category = "Adventure", img = "$baseImgUrl/9Rj8l6gElLpRL7Kj17iZhrT5Zuw.jpg"),
            Movie(id = 22, title = "Movie 22", category = "Sci Fi",    img = "$baseImgUrl/wigZBAmNrIhxp2FNGOROUAeHvdh.jpg"),
            Movie(id = 23, title = "Movie 23", category = "drama",     img = "$baseImgUrl/bvYjhsbxOBwpm8xLE5BhdA3a8CZ.jpg"),
            Movie(id = 31, title = "Movie 31", category = "Adventure", img = "$baseImgUrl/9Rj8l6gElLpRL7Kj17iZhrT5Zuw.jpg"),
            Movie(id = 32, title = "Movie 32", category = "Sci Fi",    img = "$baseImgUrl/wigZBAmNrIhxp2FNGOROUAeHvdh.jpg"),
            Movie(id = 33, title = "Movie 33", category = "drama",     img = "$baseImgUrl/bvYjhsbxOBwpm8xLE5BhdA3a8CZ.jpg"),
        )
    }
}