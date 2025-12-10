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
import com.migueltorres.starwarsapp.data.model.Vehicle
import com.migueltorres.starwarsapp.ui.components.StarWarsTopAppBar
import com.migueltorres.starwarsapp.ui.components.LoadingScreen
import com.migueltorres.starwarsapp.ui.components.ErrorScreen
import com.migueltorres.starwarsapp.utils.NetworkResult
import com.migueltorres.starwarsapp.viewmodel.VehiclesViewModel

@Composable
fun VehiclesListScreen(
    viewModel: VehiclesViewModel,
    onBackClick: () -> Unit
) {
    val vehiclesList = viewModel.vehiclesList.collectAsState()

    Scaffold(
        topBar = {
            StarWarsTopAppBar(
                title = "VEHÍCULOS",
                onBackClick = onBackClick
            )
        },
        containerColor = Color(0xFF1a1a1a)
    ) { paddingValues ->
        when (val result = vehiclesList.value) {
            is NetworkResult.Loading -> {
                LoadingScreen()
            }
            is NetworkResult.Error -> {
                ErrorScreen(
                    message = result.message,
                    onRetry = { viewModel.loadVehicles() }
                )
            }
            is NetworkResult.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF1a1a1a))
                        .padding(paddingValues)
                ) {
                    items(result.data) { vehicle ->
                        VehicleListItem(vehicle = vehicle)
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
                                        .clickable { viewModel.loadMoreVehicles() }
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
private fun VehicleListItem(vehicle: Vehicle) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF2a2a2a))
            .padding(16.dp)
    ) {
        Text(
            text = vehicle.name,
            color = Color(0xFFFFD700),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Modelo: ${vehicle.model}",
            color = Color.White,
            fontSize = 12.sp
        )

        Text(
            text = "Fabricante: ${vehicle.manufacturer}",
            color = Color.White,
            fontSize = 12.sp
        )

        Text(
            text = "Clase: ${vehicle.vehicle_class}",
            color = Color.Gray,
            fontSize = 11.sp
        )
    }
    Divider(
        color = Color(0xFF1a1a1a),
        thickness = 1.dp
    )
}