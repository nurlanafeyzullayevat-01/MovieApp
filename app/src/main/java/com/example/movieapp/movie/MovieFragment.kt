package com.example.movieapp.movie

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.GridLayoutManager
import com.example.movieapp.databinding.FragmentMovieBinding
import com.example.movieapp.util.ImageEnum
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MovieFragment : Fragment() {

    private lateinit var binding: FragmentMovieBinding
    private val movieAdapter = MovieAdapter()
    private val viewModel by viewModels<MovieViewModel>()
    private val args: MovieFragmentArgs by navArgs()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentMovieBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.geri.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.rvTop.adapter = movieAdapter
        binding.rvTop.layoutManager =
            GridLayoutManager(requireContext(), 2, GridLayoutManager.VERTICAL, false)


        when (args.imageEnum) {
            ImageEnum.MOVIE_IMAGE -> viewModel.getTopRatedMovies()
            ImageEnum.NOW_PLAYING_IMAGE -> viewModel.getNowPlaying()
            ImageEnum.POPULARITY_IMAGE -> viewModel.getPopularity()
            ImageEnum.UPCOMING_IMAGE -> viewModel.getUpcoming()
        }

        binding.textViewchange.text = when (args.imageEnum) {
            ImageEnum.MOVIE_IMAGE -> "Top Rated"
            ImageEnum.NOW_PLAYING_IMAGE -> "Now Playing"
            ImageEnum.POPULARITY_IMAGE -> "Popular"
            ImageEnum.UPCOMING_IMAGE -> "Upcoming"
            else -> ""
        }


        observeData()

    }

    private fun observeData() {
        viewModel.movieList.observe(viewLifecycleOwner) {
            movieAdapter.updateList(it)
        }

    }
}