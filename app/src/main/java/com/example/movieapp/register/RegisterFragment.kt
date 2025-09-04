package com.example.movieapp.register

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.movieapp.databinding.FragmentRegisterBinding
import com.example.movieapp.image.gone
import com.example.movieapp.image.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class RegisterFragment : Fragment() {

    private lateinit var binding: FragmentRegisterBinding
    private val viewModel by viewModels<RegisterViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding= FragmentRegisterBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeDate()

        binding.buttonsignin.setOnClickListener {
            register()
        }

        binding.textViewSignIn.setOnClickListener {
            findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
        }

        binding.imageViewBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun register() {
        val email = binding.editTextEmail.text.toString().trim()
        val password = binding.editTextPassword.text.toString().trim()

        if (email.isNotEmpty() && password.isNotEmpty()) {
            viewModel.registerUser(email, password)
        } else {
            Toast.makeText(context, "Xanaları doldurun", Toast.LENGTH_LONG).show()
        }

    }

    private fun observeDate(){
        viewModel.isError.observe(viewLifecycleOwner){
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
        }

        viewModel.isSuccess.observe(viewLifecycleOwner){
            if(it) {
                setRegisterUser()
                Toast.makeText(context, "Giriş Uğurludur", Toast.LENGTH_LONG).show()
                findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner){
            if(it) binding.animation.visible()
            else binding.animation.gone()
        }
    }

    private fun setRegisterUser(){
        val sp = requireContext().getSharedPreferences("sharedpr", Context.MODE_PRIVATE)

        sp.edit().putBoolean("isLogin", true).apply()
    }

}