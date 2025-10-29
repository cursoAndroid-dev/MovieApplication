package com.example.movieapplication.data

import com.google.gson.annotations.SerializedName

data class MovieResponse(
    @SerializedName("Search") val search: List<MovieModel>?,
    @SerializedName("Response") val responseStatus: String, // Clave crucial para el estado
    @SerializedName("Error") val error: String?, // Para mensajes de error
    @SerializedName("totalResults") val totalResults: String?
)

// data/MovieModel.kt
data class MovieModel( // Renombrada de MoviesResponse a MovieModel
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("imdbID") val imdbID: String,
    @SerializedName("Type") val type: String,
    @SerializedName("Poster") val poster: String,
)