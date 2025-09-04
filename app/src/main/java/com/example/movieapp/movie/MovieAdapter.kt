package com.example.movieapp.movie

import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.movieapp.databinding.ItemMovieBinding
import com.example.movieapp.model.Resultnow
import androidx.recyclerview.widget.RecyclerView

class MovieAdapter : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    val movieList = arrayListOf<Resultnow>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {

        val view = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {

        val item = movieList[position]
        holder.itemMovieBinding.movie = item

    }

    override fun getItemCount(): Int {
        return movieList.size
    }

    fun updateList(newList: List<Resultnow>) {
        movieList.clear()
        movieList.addAll(newList)
        notifyDataSetChanged()
    }

    class MovieViewHolder(val itemMovieBinding: ItemMovieBinding) :
        RecyclerView.ViewHolder(itemMovieBinding.root)

}