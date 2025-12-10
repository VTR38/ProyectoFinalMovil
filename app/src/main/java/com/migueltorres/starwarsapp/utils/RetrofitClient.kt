package com.migueltorres.starwarsapp.utils

import com.migueltorres.starwarsapp.data.remote.StarWarsApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://swapi.dev/api/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val starWarsApiService: StarWarsApiService by lazy {
        retrofit.create(StarWarsApiService::class.java)
    }
}