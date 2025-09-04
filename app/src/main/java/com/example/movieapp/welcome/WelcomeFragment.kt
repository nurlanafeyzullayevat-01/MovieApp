package com.example.movieapp.welcome

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.movieapp.R
import com.example.movieapp.databinding.FragmentWelcomeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class WelcomeFragment : Fragment() {

    private lateinit var binding: FragmentWelcomeBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding= FragmentWelcomeBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

       binding.buttonGetStarted.setOnClickListener {
           findNavController().navigate(WelcomeFragmentDirections.actionWelcomeFragmentToSignFragment())
       }

        val texts = listOf(
            "The best movie streaming app of the century to make your days great!",
            "Unlimited movies and shows at your fingertips.",
            "Stream anywhere, anytime — enjoy now!",
            "Join Mova and never miss a moment."
        )

        val adapter = ViewPagerAdapter(texts)
        binding.viewPager.adapter = adapter


    }

}