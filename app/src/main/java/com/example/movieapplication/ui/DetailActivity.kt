package com.example.movieapplication.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.movieapplication.R
import com.example.movieapplication.databinding.ActivityDetailBinding
import com.example.movieapplication.viewmodel.DetailViewModel
import com.squareup.picasso.Picasso
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val detailViewModel: DetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imdbId = intent.getStringExtra("EXTRA_IMDB_ID")

        if (imdbId != null) {
            // 2. Iniciar la búsqueda en el ViewModel
            detailViewModel.getMovieDetail(imdbId)
            observeDetail()
        } else {
            Toast.makeText(this, "Error: No se encontró el ID de la película.", Toast.LENGTH_LONG)
                .show()
            finish()
        }
    }
        private fun observeDetail() {
            lifecycleScope.launch {
                repeatOnLifecycle(Lifecycle.State.STARTED) {
                    detailViewModel.movieDetail.collect { movie ->
                        movie?.let {
                            Picasso.get().load(movie.poster).into(binding.ivDetail)
                            binding.tvTitleDetail.text = movie.title
                            binding.tvReleasedDetail.text = movie.released
                            binding.tvGenderDetail.text = movie.genre
                            binding.tvActorsDetail.text = movie.actors
                            binding.tvPlotDetail.text = movie.plot
                            binding.tvDirectorDetail.text = movie.director
                            binding.tvRatedDetail.text = movie.rated
                            binding.tvRuntimeDetail.text = movie.runtime
                        }
                    }
                }
            }
        }
    }


