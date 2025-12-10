package com.migueltorres.starwarsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.migueltorres.starwarsapp.data.model.Starship
import com.migueltorres.starwarsapp.data.repository.StarWarsRepository
import com.migueltorres.starwarsapp.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StarshipsViewModel(private val repository: StarWarsRepository) : ViewModel() {

    private val _starshipsList = MutableStateFlow<NetworkResult<List<Starship>>>(NetworkResult.Loading)
    val starshipsList: StateFlow<NetworkResult<List<Starship>>> = _starshipsList

    private val _allStarships = mutableListOf<Starship>()
    private val _currentPage = MutableStateFlow(1)

    init {
        loadStarships()
    }

    fun loadStarships() {
        viewModelScope.launch {
            _starshipsList.value = NetworkResult.Loading
            val result = repository.getStarships(_currentPage.value)
            _starshipsList.value = when (result) {
                is NetworkResult.Success -> {
                    _allStarships.addAll(result.data.results)
                    NetworkResult.Success(_allStarships.toList())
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

    fun loadMoreStarships() {
        viewModelScope.launch {
            _currentPage.value++
            val result = repository.getStarships(_currentPage.value)
            if (result is NetworkResult.Success) {
                _allStarships.addAll(result.data.results)
                _starshipsList.value = NetworkResult.Success(_allStarships.toList())
            }
        }
    }
}