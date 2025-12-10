package com.migueltorres.starwarsapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.migueltorres.starwarsapp.ui.components.StarWarsTopAppBar
import com.migueltorres.starwarsapp.ui.components.LoadingScreen
import com.migueltorres.starwarsapp.ui.components.ErrorScreen
import com.migueltorres.starwarsapp.ui.components.AttributeRow
import com.migueltorres.starwarsapp.utils.NetworkResult
import com.migueltorres.starwarsapp.viewmodel.PeopleViewModel

@Composable
fun PeopleDetailScreen(
    viewModel: PeopleViewModel,
    personId: String,
    onBackClick: () -> Unit
) {
    val selectedPerson = viewModel.selectedPerson.collectAsState()

    LaunchedEffect(personId) {
        viewModel.loadPeopleDetail(personId)
    }

    Scaffold(
        topBar = {
            StarWarsTopAppBar(
                title = when (val result = selectedPerson.value) {
                    is NetworkResult.Success -> result.data.name
                    else -> "DETALLE"
                },
                onBackClick = onBackClick
            )
        },
        containerColor = Color(0xFF1a1a1a)
    ) { paddingValues ->
        when (val result = selectedPerson.value) {
            is NetworkResult.Loading -> {
                LoadingScreen()
            }
            is NetworkResult.Error -> {
                ErrorScreen(
                    message = result.message,
                    onRetry = { viewModel.loadPeopleDetail(personId) }
                )
            }
            is NetworkResult.Success -> {
                val person = result.data
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF1a1a1a))
                        .padding(paddingValues)
                ) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF2a2a2a))
                                .padding(16.dp)
                        ) {
                            Text(
                                text = person.name,
                                color = Color(0xFFFFD700),
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )

                            AttributeRow("Altura:", person.height)
                            AttributeRow("Peso:", person.mass)
                            AttributeRow("Género:", person.gender)
                            AttributeRow("Color de Piel:", person.skin_color)
                            AttributeRow("Color de Ojos:", person.eye_color)
                            AttributeRow("Color de Cabello:", person.hair_color)
                            AttributeRow("Año de Nacimiento:", person.birth_year)
                        }
                    }

                    item {
                        if (person.films.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFF1a1a1a))
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "PELÍCULAS",
                                    color = Color(0xFFFFD700),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )

                                person.films.forEach { filmUrl ->
                                    Text(
                                        text = "• Film ID: ${filmUrl.split("/").filter { it.isNotEmpty() }.last()}",
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        if (person.species.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFF1a1a1a))
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "ESPECIES",
                                    color = Color(0xFFFFD700),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )

                                person.species.forEach { speciesUrl ->
                                    Text(
                                        text = "• Species ID: ${speciesUrl.split("/").filter { it.isNotEmpty() }.last()}",
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}