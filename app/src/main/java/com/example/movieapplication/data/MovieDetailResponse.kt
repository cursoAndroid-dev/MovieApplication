// data/MovieDetailResponse.kt (Para el DETALLE de la película)

import com.google.gson.annotations.SerializedName

data class MovieDetailResponse(
    @SerializedName("Title") val title: String,
    @SerializedName("Poster") val poster: String,
    @SerializedName("Rated") val rated: String,
    @SerializedName("Released") val released: String,
    @SerializedName("Runtime") val runtime: String,
    @SerializedName("Genre") val genre: String,
    @SerializedName("Director") val director: String,
    @SerializedName("Plot") val plot: String,
    @SerializedName("Actors") val actors: String,
    @SerializedName("Response") val responseStatus: String,

)