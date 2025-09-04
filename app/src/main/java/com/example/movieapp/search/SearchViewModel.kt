package com.example.movieapp.search

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.api.ApiService
import com.example.movieapp.model.Resultsrch
import com.example.movieapp.model.Resulttop
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@HiltViewModel
class SearchViewModel @Inject constructor(private val api: ApiService) : ViewModel() {

    val error = MutableLiveData<String?>()
    val searchList= MutableLiveData<List<Resultsrch>>()

    fun getSearch(query: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = api.getSearch(page = 1, query = query)
                if (response.isSuccessful) {
                    response.body()?.results?.let {
                        withContext(Dispatchers.Main) {
                            searchList.value = it
                        }
                    }
                } else {
                        error.value = "Axtarış uğursuz oldu"
                    }

            } catch (e: Exception) {
                    error.value = "Xəta baş verdi"
                }
            }
        }
    }
