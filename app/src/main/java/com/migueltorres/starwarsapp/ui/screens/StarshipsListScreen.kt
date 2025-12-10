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
import com.migueltorres.starwarsapp.data.model.Starship
import com.migueltorres.starwarsapp.ui.components.StarWarsTopAppBar
import com.migueltorres.starwarsapp.ui.components.LoadingScreen
import com.migueltorres.starwarsapp.ui.components.ErrorScreen
import com.migueltorres.starwarsapp.utils.NetworkResult
import com.migueltorres.starwarsapp.viewmodel.StarshipsViewModel

@Composable
fun StarshipsListScreen(
    viewModel: StarshipsViewModel,
    onBackClick: () -> Unit
) {
    val starshipsList = viewModel.starshipsList.collectAsState()

    Scaffold(
        topBar = {
            StarWarsTopAppBar(
                title = "NAVES ESPACIALES",
                onBackClick = onBackClick
            )
        },
        containerColor = Color(0xFF1a1a1a)
    ) { paddingValues ->
        when (val result = starshipsList.value) {
            is NetworkResult.Loading -> {
                LoadingScreen()
            }
            is NetworkResult.Error -> {
                ErrorScreen(
                    message = result.message,
                    onRetry = { viewModel.loadStarships() }
                )
            }
            is NetworkResult.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF1a1a1a))
                        .padding(paddingValues)
                ) {
                    items(result.data) { starship ->
                        StarshipListItem(starship = starship)
                    }

                    item {
                        if (result.data.size >= 10) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Cargar más",
                                    color = Color(0xFFFFD700),
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .background(Color(0xFF2a2a2a), shape = RoundedCornerShape(8.dp))
                                        .clickable { viewModel.loadMoreStarships() }
                                        .padding(12.dp)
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
private fun StarshipListItem(starship: Starship) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF2a2a2a))
            .padding(16.dp)
    ) {
        Text(
            text = starship.name,
            color = Color(0xFFFFD700),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Modelo: ${starship.model}",
            color = Color.White,
            fontSize = 12.sp
        )

        Text(
            text = "Fabricante: ${starship.manufacturer}",
            color = Color.White,
            fontSize = 12.sp
        )

        Text(
            text = "Clase: ${starship.starship_class}",
            color = Color.Gray,
            fontSize = 11.sp
        )
    }
    Divider(
        color = Color(0xFF1a1a1a),
        thickness = 1.dp
    )
}