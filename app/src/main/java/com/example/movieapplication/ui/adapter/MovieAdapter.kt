package com.example.movieapplication.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.movieapplication.data.MovieApiServices
import com.example.movieapplication.data.MovieModel
import com.example.movieapplication.databinding.MovieItemBinding
import com.squareup.picasso.Picasso

class MovieAdapter(private var list : List<MovieModel> = emptyList(),
    private val onItemClick: (String)-> Unit) : RecyclerView.Adapter<MovieViewHolder>() {

    fun updateList(list : List<MovieModel>){
        this.list = list
        notifyDataSetChanged()
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        val binding = MovieItemBinding.inflate(LayoutInflater.from(parent.context),
            parent,false)
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        holder.render(list[position],onItemClick)
    }

    override fun getItemCount(): Int {
        return list.size
    }
}

class MovieViewHolder(private val binding: MovieItemBinding) : RecyclerView.ViewHolder(binding.root){

    fun render(moviesResponse: MovieModel,
               onClickListener: (String) -> Unit){

        Picasso.get().load(moviesResponse.poster).into(binding.ivMovieItem)
        binding.tvMovieItem.text = moviesResponse.title

        binding.root.setOnClickListener {
            onClickListener(moviesResponse.imdbID)
        }

    }

}