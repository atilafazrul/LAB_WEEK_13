package com.example.lab_week_13

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.lab_week_13.adapter.MovieAdapter
import com.example.lab_week_13.databinding.ActivityMainBinding
import com.example.lab_week_13.viewmodel.MovieViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var movieAdapter: MovieAdapter
    private lateinit var viewModel: MovieViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ================= BINDING =================
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_main
        )

        // ================= ADAPTER =================
        movieAdapter = MovieAdapter { movie ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("TITLE", movie.title)
                putExtra("POSTER", movie.posterPath)
                putExtra("OVERVIEW", movie.overview)
            }
            startActivity(intent)
        }

        // ================= RECYCLER VIEW =================
        binding.movieList.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = movieAdapter
        }

        // ================= VIEWMODEL =================
        val repository =
            (application as MovieApplication).movieRepository

        viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MovieViewModel(repository) as T
                }
            }
        )[MovieViewModel::class.java]

        // ================= COLLECT DATA =================
        lifecycleScope.launch {
            viewModel.popularMovies.collect { list ->
                println("🎬 UI RECEIVED SIZE = ${list.size}")
                movieAdapter.addMovies(list)
            }
        }

        lifecycleScope.launch {
            viewModel.error.collect { error ->
                if (error.isNotEmpty()) {
                    println("❌ ERROR: $error")
                }
            }
        }
    }
}
