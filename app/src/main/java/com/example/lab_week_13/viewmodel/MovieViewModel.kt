package com.example.lab_week_13.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab_week_13.data.model.Movie
import com.example.lab_week_13.repository.MovieRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class MovieViewModel(
    private val movieRepository: MovieRepository
) : ViewModel() {

    private val _popularMovies =
        MutableStateFlow<List<Movie>>(emptyList())

    val popularMovies: StateFlow<List<Movie>> =
        _popularMovies

    private val _error =
        MutableStateFlow("")

    val error: StateFlow<String> = _error

    // 🔥 INI WAJIB ADA
    init {
        fetchMovies()
    }

    private fun fetchMovies() {
        viewModelScope.launch(Dispatchers.IO) {

            movieRepository
                .fetchMovies()
                .catch {
                    _error.value = it.message ?: "Unknown error"
                }
                .collect { list ->
                    println("🎯 VIEWMODEL RECEIVED = ${list.size}")
                    _popularMovies.value = list
                }
        }
    }
}
