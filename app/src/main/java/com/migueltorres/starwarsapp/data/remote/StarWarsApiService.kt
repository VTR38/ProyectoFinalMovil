package com.migueltorres.starwarsapp.data.remote

import com.migueltorres.starwarsapp.data.model.*
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface StarWarsApiService {

    // PEOPLE - Personajes
    @GET("people/")
    suspend fun getPeople(
        @Query("page") page: Int = 1
    ): Response<ApiResponse<People>>

    @GET("people/{id}/")
    suspend fun getPeopleDetail(
        @Path("id") id: String
    ): Response<People>

    // FILMS - Películas
    @GET("films/")
    suspend fun getFilms(): Response<ApiResponse<Film>>

    @GET("films/{id}/")
    suspend fun getFilmDetail(
        @Path("id") id: String
    ): Response<Film>

    // PLANETS - Planetas
    @GET("planets/")
    suspend fun getPlanets(
        @Query("page") page: Int = 1
    ): Response<ApiResponse<Planet>>

    @GET("planets/{id}/")
    suspend fun getPlanetDetail(
        @Path("id") id: String
    ): Response<Planet>

    // STARSHIPS - Naves
    @GET("starships/")
    suspend fun getStarships(
        @Query("page") page: Int = 1
    ): Response<ApiResponse<Starship>>

    @GET("starships/{id}/")
    suspend fun getStarshipDetail(
        @Path("id") id: String
    ): Response<Starship>

    // VEHICLES - Vehículos
    @GET("vehicles/")
    suspend fun getVehicles(
        @Query("page") page: Int = 1
    ): Response<ApiResponse<Vehicle>>

    @GET("vehicles/{id}/")
    suspend fun getVehicleDetail(
        @Path("id") id: String
    ): Response<Vehicle>

    // SPECIES - Especies
    @GET("species/")
    suspend fun getSpecies(
        @Query("page") page: Int = 1
    ): Response<ApiResponse<Species>>
}