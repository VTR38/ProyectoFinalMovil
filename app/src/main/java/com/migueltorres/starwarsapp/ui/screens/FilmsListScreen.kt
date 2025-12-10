package com.migueltorres.starwarsapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.migueltorres.starwarsapp.data.model.Film
import com.migueltorres.starwarsapp.ui.components.StarWarsTopAppBar
import com.migueltorres.starwarsapp.ui.components.LoadingScreen
import com.migueltorres.starwarsapp.ui.components.ErrorScreen
import com.migueltorres.starwarsapp.utils.NetworkResult
import com.migueltorres.starwarsapp.viewmodel.FilmsViewModel

@Composable
fun FilmsListScreen(
    viewModel: FilmsViewModel,
    onFilmClick: (String) -> Unit,
    onBackClick: () -> Unit
) {
    val filmsList = viewModel.filmsList.collectAsState()

    Scaffold(
        topBar = {
            StarWarsTopAppBar(
                title = "PELÍCULAS",
                onBackClick = onBackClick
            )
        },
        containerColor = Color(0xFF1a1a1a)
    ) { paddingValues ->
        when (val result = filmsList.value) {
            is NetworkResult.Loading -> {
                LoadingScreen()
            }
            is NetworkResult.Error -> {
                ErrorScreen(
                    message = result.message,
                    onRetry = { viewModel.loadFilms() }
                )
            }
            is NetworkResult.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF1a1a1a))
                        .padding(paddingValues)
                ) {
                    items(result.data) { film ->
                        FilmListItem(
                            film = film,
                            onClick = {
                                val id = film.url.split("/").filter { it.isNotEmpty() }.last()
                                onFilmClick(id)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilmListItem(
    film: Film,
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
                    text = film.title,
                    color = Color(0xFFFFD700),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "Episodio ${film.episode_id}",
                    color = Color.White,
                    fontSize = 12.sp
                )
                Text(
                    text = "Año: ${film.release_date}",
                    color = Color.Gray,
                    fontSize = 11.sp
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