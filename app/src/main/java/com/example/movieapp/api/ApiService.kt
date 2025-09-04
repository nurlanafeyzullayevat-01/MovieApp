package com.example.movieapp.api

import com.example.movieapp.model.NowResponseModel
import com.example.movieapp.model.PopularityResponseModel
import com.example.movieapp.model.SearchResponseModel
import com.example.movieapp.model.TopResponseModel
import com.example.movieapp.model.UpcomingResponseModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(@Query("api_key") apiKey: String): Response<TopResponseModel>

    @GET("movie/now_playing")
    suspend fun getNowPlaying(@Query("api_key") apiKey: String): Response<NowResponseModel>

    @GET("movie/popular_list")
    suspend fun getPopularity(@Query("api_key") apiKey: String): Response<PopularityResponseModel>

    @GET("movie/upcoming_list")
    suspend fun getUpcoming(@Query("api_key") apiKey: String): Response<UpcomingResponseModel>

    @GET("search/movie")
    suspend fun getSearch(@Query("page") page: Int, @Query("query") query: String): Response<SearchResponseModel>

}