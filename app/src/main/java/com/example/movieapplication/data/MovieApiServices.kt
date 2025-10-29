package com.example.movieapplication.data

import MovieDetailResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiServices {

    @GET("/")
    suspend fun getSearch(
        @Query("s") title: String?,
        @Query("apikey") apiKey: String = "deaa3a5a"
    ): MovieResponse

    @GET("/")
    suspend fun getDetail(
        @Query("i") imdbId: String,
        @Query("apikey") apiKey: String = "deaa3a5a"
    ): MovieDetailResponse
}