package com.migueltorres.starwarsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.migueltorres.starwarsapp.data.model.Film
import com.migueltorres.starwarsapp.data.repository.StarWarsRepository
import com.migueltorres.starwarsapp.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FilmsViewModel(private val repository: StarWarsRepository) : ViewModel() {

    private val _filmsList = MutableStateFlow<NetworkResult<List<Film>>>(NetworkResult.Loading)
    val filmsList: StateFlow<NetworkResult<List<Film>>> = _filmsList

    private val _selectedFilm = MutableStateFlow<NetworkResult<Film>>(NetworkResult.Loading)
    val selectedFilm: StateFlow<NetworkResult<Film>> = _selectedFilm

    init {
        loadFilms()
    }

    fun loadFilms() {
        viewModelScope.launch {
            _filmsList.value = NetworkResult.Loading
            val result = repository.getFilms()
            _filmsList.value = when (result) {
                is NetworkResult.Success -> {
                    NetworkResult.Success(result.data.results.sortedBy { it.episode_id })
                }
                is NetworkResult.Error -> {
                    NetworkResult.Error(result.message)
                }
                is NetworkResult.Loading -> {
                    NetworkResult.Loading
                }
            }
        }
    }

    fun loadFilmDetail(id: String) {
        viewModelScope.launch {
            _selectedFilm.value = NetworkResult.Loading
            _selectedFilm.value = repository.getFilmDetail(id)
        }
    }
}