package com.migueltorres.starwarsapp.data.repository

import com.migueltorres.starwarsapp.data.model.*
import com.migueltorres.starwarsapp.data.remote.StarWarsApiService
import com.migueltorres.starwarsapp.utils.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class StarWarsRepository(private val apiService: StarWarsApiService) {

    // PEOPLE
    suspend fun getPeople(page: Int = 1): NetworkResult<ApiResponse<People>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPeople(page)
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }

    suspend fun getPeopleDetail(id: String): NetworkResult<People> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPeopleDetail(id)
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }

    // FILMS
    suspend fun getFilms(): NetworkResult<ApiResponse<Film>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getFilms()
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }

    suspend fun getFilmDetail(id: String): NetworkResult<Film> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getFilmDetail(id)
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }

    // PLANETS
    suspend fun getPlanets(page: Int = 1): NetworkResult<ApiResponse<Planet>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPlanets(page)
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }

    // STARSHIPS
    suspend fun getStarships(page: Int = 1): NetworkResult<ApiResponse<Starship>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getStarships(page)
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }

    // VEHICLES
    suspend fun getVehicles(page: Int = 1): NetworkResult<ApiResponse<Vehicle>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getVehicles(page)
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }

    // SPECIES
    suspend fun getSpecies(page: Int = 1): NetworkResult<ApiResponse<Species>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getSpecies(page)
                if (response.isSuccessful && response.body() != null) {
                    NetworkResult.Success(response.body()!!)
                } else {
                    NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                NetworkResult.Error(e.message ?: "Error desconocido")
            }
        }
    }
}