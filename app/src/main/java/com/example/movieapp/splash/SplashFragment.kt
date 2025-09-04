package com.example.movieapp.splash

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.movieapp.R
import com.example.movieapp.databinding.FragmentSplashBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment : Fragment() {

    private lateinit var binding: FragmentSplashBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding= FragmentSplashBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        checkUser()
    }

    private fun checkUser() {
        val sp = requireContext().getSharedPreferences("sharedpr", Context.MODE_PRIVATE)

        val isLogin = sp.getBoolean("isLogin", false)

        lifecycleScope.launch {
            delay(5000)

            if(isLogin){
                findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToWelcomeFragment())
            }else{
                findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToWelcomeFragment())
            }
        }


    }

}