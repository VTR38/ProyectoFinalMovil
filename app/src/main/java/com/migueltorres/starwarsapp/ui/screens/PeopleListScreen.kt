package com.migueltorres.starwarsapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.migueltorres.starwarsapp.data.model.People
import com.migueltorres.starwarsapp.ui.components.SearchBar
import com.migueltorres.starwarsapp.ui.components.StarWarsTopAppBar
import com.migueltorres.starwarsapp.ui.components.LoadingScreen
import com.migueltorres.starwarsapp.ui.components.ErrorScreen
import com.migueltorres.starwarsapp.utils.NetworkResult
import com.migueltorres.starwarsapp.viewmodel.PeopleViewModel

@Composable
fun PeopleListScreen(
    viewModel: PeopleViewModel,
    onPersonClick: (String) -> Unit,
    onBackClick: () -> Unit
) {
    val peopleList = viewModel.peopleList.collectAsState()
    val filteredPeople = viewModel.filteredPeople.collectAsState()
    val searchQuery = viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            StarWarsTopAppBar(
                title = "PERSONAJES",
                onBackClick = onBackClick
            )
        },
        containerColor = Color(0xFF1a1a1a)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1a1a1a))
                .padding(paddingValues)
        ) {
            SearchBar(
                query = searchQuery.value,
                onQueryChange = { viewModel.searchPeople(it) }
            )

            when (val result = peopleList.value) {
                is NetworkResult.Loading -> {
                    LoadingScreen()
                }
                is NetworkResult.Error -> {
                    ErrorScreen(
                        message = result.message,
                        onRetry = { viewModel.loadPeople() }
                    )
                }
                is NetworkResult.Success -> {
                    if (filteredPeople.value.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No se encontraron personajes",
                                color = Color.White
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color(0xFF1a1a1a))
                        ) {
                            items(filteredPeople.value) { person ->
                                PeopleListItem(
                                    person = person,
                                    onClick = {
                                        val id = person.url.split("/").filter { it.isNotEmpty() }.last()
                                        onPersonClick(id)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PeopleListItem(
    person: People,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .background(Color(0xFF2a2a2a))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = person.name,
                    color = Color(0xFFFFD700),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "Género: ${person.gender}",
                    color = Color.White,
                    fontSize = 12.sp
                )
            }
            Text(
                text = "→",
                color = Color(0xFFFFD700),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
    Divider(
        color = Color(0xFF1a1a1a),
        thickness = 1.dp
    )
}