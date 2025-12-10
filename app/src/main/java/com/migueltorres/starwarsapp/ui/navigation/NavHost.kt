package com.migueltorres.starwarsapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.migueltorres.starwarsapp.ui.screens.HomeScreen
import com.migueltorres.starwarsapp.ui.screens.PeopleListScreen
import com.migueltorres.starwarsapp.ui.screens.PeopleDetailScreen
import com.migueltorres.starwarsapp.ui.screens.FilmsListScreen
import com.migueltorres.starwarsapp.ui.screens.FilmDetailScreen
import com.migueltorres.starwarsapp.ui.screens.PlanetsListScreen
import com.migueltorres.starwarsapp.ui.screens.StarshipsListScreen
import com.migueltorres.starwarsapp.ui.screens.VehiclesListScreen
import com.migueltorres.starwarsapp.viewmodel.*
import com.migueltorres.starwarsapp.data.repository.StarWarsRepository
import com.migueltorres.starwarsapp.utils.RetrofitClient

object Routes {
    const val HOME = "home"
    const val PEOPLE_LIST = "people_list"
    const val PEOPLE_DETAIL = "people_detail/{id}"
    const val FILMS_LIST = "films_list"
    const val FILM_DETAIL = "film_detail/{id}"
    const val PLANETS_LIST = "planets_list"
    const val STARSHIPS_LIST = "starships_list"
    const val VEHICLES_LIST = "vehicles_list"
}

class ViewModelFactory(private val repository: StarWarsRepository) {
    fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return when (modelClass) {
            PeopleViewModel::class.java -> PeopleViewModel(repository) as T
            FilmsViewModel::class.java -> FilmsViewModel(repository) as T
            PlanetsViewModel::class.java -> PlanetsViewModel(repository) as T
            StarshipsViewModel::class.java -> StarshipsViewModel(repository) as T
            VehiclesViewModel::class.java -> VehiclesViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
        }
    }
}

@Composable
fun AppNavHost(navController: NavHostController) {
    val repository = StarWarsRepository(RetrofitClient.starWarsApiService)

    // Crear ViewModels una sola vez
    val peopleViewModel: PeopleViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return PeopleViewModel(repository) as T
            }
        }
    )

    val filmsViewModel: FilmsViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return FilmsViewModel(repository) as T
            }
        }
    )

    val planetsViewModel: PlanetsViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return PlanetsViewModel(repository) as T
            }
        }
    )

    val starshipsViewModel: StarshipsViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return StarshipsViewModel(repository) as T
            }
        }
    )

    val vehiclesViewModel: VehiclesViewModel = viewModel(
        factory = object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return VehiclesViewModel(repository) as T
            }
        }
    )

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onPeopleClick = { navController.navigate(Routes.PEOPLE_LIST) },
                onFilmsClick = { navController.navigate(Routes.FILMS_LIST) },
                onPlanetsClick = { navController.navigate(Routes.PLANETS_LIST) },
                onStarshipsClick = { navController.navigate(Routes.STARSHIPS_LIST) },
                onVehiclesClick = { navController.navigate(Routes.VEHICLES_LIST) }
            )
        }

        composable(Routes.PEOPLE_LIST) {
            PeopleListScreen(
                viewModel = peopleViewModel,
                onPersonClick = { id ->
                    navController.navigate("people_detail/$id")
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.PEOPLE_DETAIL) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            if (id != null) {
                PeopleDetailScreen(
                    viewModel = peopleViewModel,
                    personId = id,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        composable(Routes.FILMS_LIST) {
            FilmsListScreen(
                viewModel = filmsViewModel,
                onFilmClick = { id ->
                    navController.navigate("film_detail/$id")
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.FILM_DETAIL) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            if (id != null) {
                FilmDetailScreen(
                    viewModel = filmsViewModel,
                    filmId = id,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        composable(Routes.PLANETS_LIST) {
            PlanetsListScreen(
                viewModel = planetsViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.STARSHIPS_LIST) {
            StarshipsListScreen(
                viewModel = starshipsViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Routes.VEHICLES_LIST) {
            VehiclesListScreen(
                viewModel = vehiclesViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}