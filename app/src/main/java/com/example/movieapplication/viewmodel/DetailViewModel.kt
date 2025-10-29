package com.example.movieapplication.viewmodel

import MovieDetailResponse
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapplication.data.MovieApiServices
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val movieApiServices: MovieApiServices
) : ViewModel() {

    // 1. Estado para almacenar el detalle (puede ser null inicialmente)
    private val _movieDetail = MutableStateFlow<MovieDetailResponse?>(null)
    val movieDetail: StateFlow<MovieDetailResponse?> = _movieDetail

    // 2. Función para buscar la película por ID
    fun getMovieDetail(imdbId: String) {
        viewModelScope.launch {
            try {
                val response = movieApiServices.getDetail(imdbId)

                // 3. Manejo de la respuesta de la API (igual que en el MainViewModel)
                if (response.responseStatus == "True") {
                    _movieDetail.value = response
                } else {
                    Log.e("DETAIL_VM", "Error en la API: $response")
                    // Aquí podrías emitir un error para mostrar un Toast en la Activity
                }
            } catch (e: Exception) {
                Log.e("DETAIL_VM", "Error de red/conversión: ${e.message}")
            }
        }
    }
}