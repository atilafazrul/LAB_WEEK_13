package com.example.lab_week_13.repository

import com.example.lab_week_13.data.MovieService
import com.example.lab_week_13.data.database.MovieDatabase
import com.example.lab_week_13.data.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MovieRepository(
    private val movieService: MovieService,
    private val movieDatabase: MovieDatabase
) {

    private val apiKey = "fe0b306c7ed0ad558052346dac7dbc59"

    fun fetchMovies(): Flow<List<Movie>> = flow {

        val movieDao = movieDatabase.movieDao()

        // 1️⃣ CEK DATABASE
        val cachedMovies = movieDao.getMovies()
        println("📦 DB SIZE = ${cachedMovies.size}")

        if (cachedMovies.isNotEmpty()) {
            emit(cachedMovies)
            return@flow
        }

        // 2️⃣ FETCH API
        val response = movieService.getPopularMovies(apiKey)
        val moviesFromApi = response.results
        println("🌐 API SIZE = ${moviesFromApi.size}")

        // 3️⃣ SIMPAN KE DB
        movieDao.addMovies(moviesFromApi)

        // 4️⃣ EMIT KE UI
        emit(moviesFromApi)

    }.flowOn(Dispatchers.IO)

    suspend fun fetchMoviesFromNetwork() {
        try {
            val response = movieService.getPopularMovies(apiKey)
            val movies = response.results
            movieDatabase.movieDao().addMovies(movies)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
