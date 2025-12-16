package com.example.lab_week_13.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json

@Entity(tableName = "movies")
data class Movie(

    @PrimaryKey
    val id: Int,

    val title: String,

    @Json(name = "overview")
    val overview: String? = "",

    @Json(name = "release_date")
    val releaseDate: String? = "",

    val popularity: Double = 0.0,

    @Json(name = "poster_path")
    val posterPath: String? = ""
)
