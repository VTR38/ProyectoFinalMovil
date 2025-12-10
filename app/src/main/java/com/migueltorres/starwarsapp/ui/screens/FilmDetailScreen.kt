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
import com.migueltorres.starwarsapp.viewmodel.FilmsViewModel

@Composable
fun FilmDetailScreen(
    viewModel: FilmsViewModel,
    filmId: String,
    onBackClick: () -> Unit
) {
    val selectedFilm = viewModel.selectedFilm.collectAsState()

    LaunchedEffect(filmId) {
        viewModel.loadFilmDetail(filmId)
    }

    Scaffold(
        topBar = {
            StarWarsTopAppBar(
                title = when (val result = selectedFilm.value) {
                    is NetworkResult.Success -> result.data.title
                    else -> "DETALLE"
                },
                onBackClick = onBackClick
            )
        },
        containerColor = Color(0xFF1a1a1a)
    ) { paddingValues ->
        when (val result = selectedFilm.value) {
            is NetworkResult.Loading -> {
                LoadingScreen()
            }
            is NetworkResult.Error -> {
                ErrorScreen(
                    message = result.message,
                    onRetry = { viewModel.loadFilmDetail(filmId) }
                )
            }
            is NetworkResult.Success -> {
                val film = result.data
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
                                text = film.title,
                                color = Color(0xFFFFD700),
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )

                            AttributeRow("Episodio:", "${film.episode_id}")
                            AttributeRow("Director:", film.director)
                            AttributeRow("Productor:", film.producer)
                            AttributeRow("Año de Estreno:", film.release_date)
                        }
                    }

                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF1a1a1a))
                                .padding(16.dp)
                        ) {
                            Text(
                                text = "SINOPSIS",
                                color = Color(0xFFFFD700),
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )

                            Text(
                                text = film.opening_crawl,
                                color = Color.White,
                                fontSize = 12.sp,
                                lineHeight = 18.sp
                            )
                        }
                    }

                    item {
                        if (film.characters.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFF1a1a1a))
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "PERSONAJES (${film.characters.size})",
                                    color = Color(0xFFFFD700),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                film.characters.take(10).forEach { charUrl ->
                                    Text(
                                        text = "• ID: ${charUrl.split("/").filter { it.isNotEmpty() }.last()}",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    )
                                }

                                if (film.characters.size > 10) {
                                    Text(
                                        text = "+ ${film.characters.size - 10} más",
                                        color = Color.Gray,
                                        fontSize = 10.sp,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        if (film.planets.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFF1a1a1a))
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "PLANETAS (${film.planets.size})",
                                    color = Color(0xFFFFD700),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                film.planets.forEach { planetUrl ->
                                    Text(
                                        text = "• ID: ${planetUrl.split("/").filter { it.isNotEmpty() }.last()}",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        if (film.starships.isNotEmpty()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFF1a1a1a))
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "NAVES (${film.starships.size})",
                                    color = Color(0xFFFFD700),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                film.starships.forEach { shipUrl ->
                                    Text(
                                        text = "• ID: ${shipUrl.split("/").filter { it.isNotEmpty() }.last()}",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        modifier = Modifier.padding(vertical = 2.dp)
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