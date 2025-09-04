package com.example.movieapp.login

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.movieapp.R
import com.example.movieapp.databinding.FragmentLoginBinding
import com.example.movieapp.image.gone
import com.example.movieapp.image.visible
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class LoginFragment : Fragment() {

    private lateinit var binding: FragmentLoginBinding
    private val viewModel by viewModels<LoginViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding= FragmentLoginBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeDate()

        binding.buttonsignin.setOnClickListener {
            login()
        }

      binding.imageViewBack.setOnClickListener {
          findNavController().popBackStack()
      }
    }


    private fun login(){
        val email = binding.editTextEmail.text.toString().trim()
        val password = binding.editTextPassword.text.toString().trim()

        if(email.isNotEmpty() && password.isNotEmpty()){
            viewModel.loginUser(email,password)
        }else{
            Toast.makeText(context,"Xanaları doldurun", Toast.LENGTH_LONG).show()
        }

    }

    private fun observeDate(){
        viewModel.isError.observe(viewLifecycleOwner){
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
        }

        viewModel.isSuccess.observe(viewLifecycleOwner){
            if(it) {
                setLoginUser()
                Toast.makeText(context, "Giriş Uğurludur", Toast.LENGTH_LONG).show()
                findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToHomeFragment())
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner){
            if(it) binding.animation.visible()
            else binding.animation.gone()
        }
    }

    private fun setLoginUser(){
        val sp = requireContext().getSharedPreferences("sharedpr", Context.MODE_PRIVATE)

        sp.edit().putBoolean("isLogin", true).apply()
    }

}