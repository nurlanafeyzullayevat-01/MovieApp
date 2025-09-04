package com.example.movieapp.movie

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.api.ApiService
import com.example.movieapp.model.Resultnow
import com.example.movieapp.model.Resultpop
import com.example.movieapp.model.Resulttop
import com.example.movieapp.model.Resultup
import com.example.movieapp.util.Constants.API_KEY
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@HiltViewModel
class MovieViewModel @Inject constructor(private val api: ApiService) : ViewModel() {

    val movieList = MutableLiveData<List<Resultnow>>()
    val error = MutableLiveData<String>()
    val homeList = MutableLiveData<List<Resulttop>>()
    val popularityLits = MutableLiveData<List<Resultpop>>()
    val upList = MutableLiveData<List<Resultup>>()


    fun getTopRatedMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = api.getTopRatedMovies(API_KEY)
                if (response.isSuccessful) {
                    response.body()?.results?.let { results ->
                        withContext(Dispatchers.Main) {
                            homeList.value = results

                        }
                    }
                }
            } catch (e: Exception) {
                error.value = "Xəta baş verdi"
            }
        }
    }

    fun getNowPlaying() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = api.getNowPlaying(API_KEY)
                if (response.isSuccessful) {
                    response.body()?.results?.let { results ->
                        withContext(Dispatchers.Main) {
                            movieList.value = results
                        }
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    error.value = "Xəta baş verdi"
                }
            }
        }
    }

    fun getPopularity() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = api.getPopularity(API_KEY)
                if (response.isSuccessful) {
                    response.body()?.results?.let { results ->
                        withContext(Dispatchers.Main) {
                            popularityLits.value = results

                        }
                    }
                }
            } catch (e: Exception) {
                error.value = "Xəta baş verdi"
            }
        }
    }

    fun getUpcoming() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = api.getUpcoming(API_KEY)
                if (response.isSuccessful) {
                    response.body()?.results?.let { results ->
                        withContext(Dispatchers.Main) {
                            upList.value = results

                        }
                    }
                }
            } catch (e: Exception) {
                error.value = "Xəta baş verdi"
            }
        }
    }

}