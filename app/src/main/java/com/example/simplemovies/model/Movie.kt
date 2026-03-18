package com.example.simplemovies.model

import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val id: Int,
    val title: String,
    val category: String,
    val img: String
)