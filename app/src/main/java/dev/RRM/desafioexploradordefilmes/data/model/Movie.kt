package dev.RRM.desafioexploradordefilmes.data.model

import com.google.gson.annotations.SerializedName

data class Movie(
    val id: Int,
    val title: String,
    @SerializedName("poster_path")
    val posterPath: String,
    @SerializedName("release_date")
    val releaseDate: String,
    val overview: String,
    @SerializedName("vote_average")
    val voteAverage: Double = 0.0
)
