package com.migueltorres.starwarsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.migueltorres.starwarsapp.data.model.Planet
import com.migueltorres.starwarsapp.data.repository.StarWarsRepository
import com.migueltorres.starwarsapp.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlanetsViewModel(private val repository: StarWarsRepository) : ViewModel() {

    private val _planetsList = MutableStateFlow<NetworkResult<List<Planet>>>(NetworkResult.Loading)
    val planetsList: StateFlow<NetworkResult<List<Planet>>> = _planetsList

    private val _allPlanets = mutableListOf<Planet>()
    private val _currentPage = MutableStateFlow(1)

    init {
        loadPlanets()
    }

    fun loadPlanets() {
        viewModelScope.launch {
            _planetsList.value = NetworkResult.Loading
            val result = repository.getPlanets(_currentPage.value)
            _planetsList.value = when (result) {
                is NetworkResult.Success -> {
                    _allPlanets.addAll(result.data.results)
                    NetworkResult.Success(_allPlanets.toList())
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

    fun loadMorePlanets() {
        viewModelScope.launch {
            _currentPage.value++
            val result = repository.getPlanets(_currentPage.value)
            if (result is NetworkResult.Success) {
                _allPlanets.addAll(result.data.results)
                _planetsList.value = NetworkResult.Success(_allPlanets.toList())
            }
        }
    }
}