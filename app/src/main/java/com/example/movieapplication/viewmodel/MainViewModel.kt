package com.example.movieapplication.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapplication.data.MovieApiServices
import com.example.movieapplication.data.MovieModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val movieApiServices: MovieApiServices): ViewModel() {

    private val _movies = MutableStateFlow<List<MovieModel>>(emptyList())
    val movies : StateFlow<List<MovieModel>> = _movies

    fun searchMovies(title: String) { // Renombrada y corregida
        viewModelScope.launch {
            val searchTerm = title.trim().takeIf { it.isNotBlank() }
            if (searchTerm.isNullOrBlank()) {
                _movies.value = emptyList()
                return@launch
            }

            try {
                val response = movieApiServices.getSearch(searchTerm)

                if (response.responseStatus == "True" && response.search != null) {
                    _movies.value = response.search
                } else {
                    // Manejo de error de la API
                    Log.e("ERROR API", response.error ?: "No se encontró la película o error desconocido.")
                    _movies.value = emptyList()
                }
            } catch (e: Exception) {
                // Manejo de errores de red/conexión
                Log.e("ERROR RED", "Fallo en la llamada a la API: ${e.message}")
                _movies.value = emptyList()
            }
        }
    }
}