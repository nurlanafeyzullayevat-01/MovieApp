package com.example.movieapp.sign

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.movieapp.R
import com.example.movieapp.databinding.FragmentSignBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SignFragment : Fragment() {

    private lateinit var binding: FragmentSignBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding= FragmentSignBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.imageViewback.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.textViewRegister.setOnClickListener {
                findNavController().navigate(SignFragmentDirections.actionSignFragmentToRegisterFragment())

        }

        binding.buttonLogin.setOnClickListener {
            findNavController().navigate(SignFragmentDirections.actionSignFragmentToLoginFragment())
        }

    }

}