package com.example.lab_week_13

import android.app.Application
import com.example.lab_week_13.data.MovieService
import com.example.lab_week_13.data.database.MovieDatabase
import com.example.lab_week_13.repository.MovieRepository
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class MovieApplication : Application() {

    lateinit var movieRepository: MovieRepository
        private set

    override fun onCreate() {
        super.onCreate()

        // ================= MOSHI (FIX UTAMA) =================
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory()) // ❗❗ WAJIB
            .build()

        // ================= RETROFIT =================
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()

        val movieService =
            retrofit.create(MovieService::class.java)

        // ================= ROOM DATABASE =================
        val movieDatabase =
            MovieDatabase.getInstance(this)

        // ================= REPOSITORY =================
        movieRepository =
            MovieRepository(
                movieService = movieService,
                movieDatabase = movieDatabase
            )
    }
}
