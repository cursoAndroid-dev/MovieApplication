package com.example.movieapplication.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView.*
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapplication.R
import com.example.movieapplication.databinding.ActivityMainBinding
import com.example.movieapplication.ui.adapter.MovieAdapter
import com.example.movieapplication.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val mainViewModel: MainViewModel by viewModels()
    private lateinit var movieAdapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initUi()
    }

    private fun initUi(){
        movieAdapter = MovieAdapter(){navigateToDetail(it)}
        binding.rvHome.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = movieAdapter
        }
        initSearch()
        observarFlow()
    }

    private fun initSearch(){
        binding.searchHome.setOnQueryTextListener(object : OnQueryTextListener{
            override fun onQueryTextSubmit(query: String?): Boolean {
                val searchTerm = query?.trim()
                if (!searchTerm.isNullOrBlank()) {
                    // Llama al ViewModel para iniciar la búsqueda
                    mainViewModel.searchMovies(searchTerm)
                } else {
                    // Si está vacío, puede que quieras volver a mostrar todos los personajes
                    mainViewModel.searchMovies("")

                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return false
            }
        })
    }

    private fun observarFlow(){

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                mainViewModel.movies.collect {
                    movieAdapter.updateList(it)
                }
            }
        }
    }

    private fun navigateToDetail(imdbId: String) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("EXTRA_IMDB_ID", imdbId) // Pasar el ID como extra
        }
        startActivity(intent)
    }
}