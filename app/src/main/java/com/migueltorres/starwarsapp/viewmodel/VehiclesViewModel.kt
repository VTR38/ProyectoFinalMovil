package com.migueltorres.starwarsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.migueltorres.starwarsapp.data.model.Vehicle
import com.migueltorres.starwarsapp.data.repository.StarWarsRepository
import com.migueltorres.starwarsapp.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class VehiclesViewModel(private val repository: StarWarsRepository) : ViewModel() {

    private val _vehiclesList = MutableStateFlow<NetworkResult<List<Vehicle>>>(NetworkResult.Loading)
    val vehiclesList: StateFlow<NetworkResult<List<Vehicle>>> = _vehiclesList

    private val _allVehicles = mutableListOf<Vehicle>()
    private val _currentPage = MutableStateFlow(1)

    init {
        loadVehicles()
    }

    fun loadVehicles() {
        viewModelScope.launch {
            _vehiclesList.value = NetworkResult.Loading
            val result = repository.getVehicles(_currentPage.value)
            _vehiclesList.value = when (result) {
                is NetworkResult.Success -> {
                    _allVehicles.addAll(result.data.results)
                    NetworkResult.Success(_allVehicles.toList())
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

    fun loadMoreVehicles() {
        viewModelScope.launch {
            _currentPage.value++
            val result = repository.getVehicles(_currentPage.value)
            if (result is NetworkResult.Success) {
                _allVehicles.addAll(result.data.results)
                _vehiclesList.value = NetworkResult.Success(_allVehicles.toList())
            }
        }
    }
}