package com.migueltorres.starwarsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.migueltorres.starwarsapp.data.model.People
import com.migueltorres.starwarsapp.data.repository.StarWarsRepository
import com.migueltorres.starwarsapp.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PeopleViewModel(
    private val repository: StarWarsRepository
) : ViewModel() {

    private val _peopleList = MutableStateFlow<NetworkResult<List<People>>>(NetworkResult.Loading)
    val peopleList: StateFlow<NetworkResult<List<People>>> = _peopleList

    private val _allPeople = mutableListOf<People>()

    private val _filteredPeople = MutableStateFlow<List<People>>(emptyList())
    val filteredPeople: StateFlow<List<People>> = _filteredPeople

    private val _selectedPerson = MutableStateFlow<NetworkResult<People>>(NetworkResult.Loading)
    val selectedPerson: StateFlow<NetworkResult<People>> = _selectedPerson

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    init {
        loadPeople()
    }

    fun loadPeople() {
        viewModelScope.launch {
            _peopleList.value = NetworkResult.Loading
            val result = repository.getPeople()
            _peopleList.value = when (result) {
                is NetworkResult.Success -> {
                    _allPeople.clear()
                    _allPeople.addAll(result.data.results)
                    _filteredPeople.value = result.data.results
                    NetworkResult.Success(result.data.results)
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

    fun searchPeople(query: String) {
        _searchQuery.value = query
        _filteredPeople.value = if (query.isEmpty()) {
            _allPeople
        } else {
            _allPeople.filter {
                it.name.contains(query, ignoreCase = true)
            }
        }
    }

    fun loadPeopleDetail(id: String) {
        viewModelScope.launch {
            _selectedPerson.value = NetworkResult.Loading
            _selectedPerson.value = repository.getPeopleDetail(id)
        }
    }
}