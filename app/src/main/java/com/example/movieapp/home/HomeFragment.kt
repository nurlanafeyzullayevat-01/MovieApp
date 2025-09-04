package com.example.movieapp.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapp.databinding.FragmentHomeBinding
import com.example.movieapp.util.ImageEnum
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private val homeAdapter = HomeAdapter()
    private val viewModel by viewModels<HomeViewModel>()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentHomeBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.imageView19.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToSearchFragment())
        }


        binding.textViewTop.setOnClickListener {
            viewModel.selectCategory("Top Rated")
            val action = HomeFragmentDirections.actionHomeFragmentToMovieFragment(ImageEnum.MOVIE_IMAGE)
            findNavController().navigate(action)
        }


        binding.textViewNow.setOnClickListener {
            viewModel.selectCategory("Now Playing")
            val action = HomeFragmentDirections.actionHomeFragmentToMovieFragment(ImageEnum.NOW_PLAYING_IMAGE)
            findNavController().navigate(action)
        }

        binding.textViewPoply.setOnClickListener {
            viewModel.selectCategory("Popular")
            val action = HomeFragmentDirections.actionHomeFragmentToMovieFragment(ImageEnum.POPULARITY_IMAGE)
            findNavController().navigate(action)
        }

        binding.textViewupcom.setOnClickListener {
            viewModel.selectCategory("Upcoming")
            val action = HomeFragmentDirections.actionHomeFragmentToMovieFragment(ImageEnum.UPCOMING_IMAGE)
            findNavController().navigate(action)
        }

        binding.imageView19.setOnClickListener {
           findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToSearchFragment())
        }

        binding.rvTop.adapter = homeAdapter
        binding.rvTop.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)



        observeData()
        viewModel.getTopRatedMovies()
        viewModel.getNowPlaying()
        viewModel.getPopularity()
        viewModel.getUpcoming()
    }

    private fun observeData() {
        viewModel.homeList.observe(viewLifecycleOwner) {
            homeAdapter.updateList(it)
        }



    }
}