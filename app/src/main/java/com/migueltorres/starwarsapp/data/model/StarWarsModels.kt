package com.migueltorres.starwarsapp.data.model

// Respuesta genérica de la API
data class ApiResponse<T>(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<T>
)

// Modelos de Personajes
data class People(
    val id: Int = 0,
    val url: String = "",
    val name: String = "",
    val height: String = "",
    val mass: String = "",
    val hair_color: String = "",
    val skin_color: String = "",
    val eye_color: String = "",
    val birth_year: String = "",
    val gender: String = "",
    val homeworld: String = "",
    val films: List<String> = emptyList(),
    val species: List<String> = emptyList(),
    val vehicles: List<String> = emptyList(),
    val starships: List<String> = emptyList(),
    val created: String = "",
    val edited: String = ""
)

// Modelos de Películas
data class Film(
    val id: Int = 0,
    val url: String = "",
    val title: String = "",
    val episode_id: Int = 0,
    val opening_crawl: String = "",
    val director: String = "",
    val producer: String = "",
    val release_date: String = "",
    val characters: List<String> = emptyList(),
    val planets: List<String> = emptyList(),
    val starships: List<String> = emptyList(),
    val vehicles: List<String> = emptyList(),
    val species: List<String> = emptyList(),
    val created: String = "",
    val edited: String = ""
)

// Modelos de Planetas
data class Planet(
    val id: Int = 0,
    val url: String = "",
    val name: String = "",
    val rotation_period: String = "",
    val orbital_period: String = "",
    val diameter: String = "",
    val climate: String = "",
    val gravity: String = "",
    val terrain: String = "",
    val surface_water: String = "",
    val population: String = "",
    val residents: List<String> = emptyList(),
    val films: List<String> = emptyList(),
    val created: String = "",
    val edited: String = ""
)

// Modelos de Naves
data class Starship(
    val id: Int = 0,
    val url: String = "",
    val name: String = "",
    val model: String = "",
    val manufacturer: String = "",
    val cost_in_credits: String = "",
    val length: String = "",
    val max_atmosphering_speed: String = "",
    val crew: String = "",
    val passengers: String = "",
    val cargo_capacity: String = "",
    val consumables: String = "",
    val hyperdrive_rating: String = "",
    val MGLT: String = "",
    val starship_class: String = "",
    val pilots: List<String> = emptyList(),
    val films: List<String> = emptyList(),
    val created: String = "",
    val edited: String = ""
)

// Modelos de Vehículos
data class Vehicle(
    val id: Int = 0,
    val url: String = "",
    val name: String = "",
    val model: String = "",
    val manufacturer: String = "",
    val cost_in_credits: String = "",
    val length: String = "",
    val max_atmosphering_speed: String = "",
    val crew: String = "",
    val passengers: String = "",
    val cargo_capacity: String = "",
    val consumables: String = "",
    val vehicle_class: String = "",
    val pilots: List<String> = emptyList(),
    val films: List<String> = emptyList(),
    val created: String = "",
    val edited: String = ""
)

// Modelos de Especies
data class Species(
    val id: Int = 0,
    val url: String = "",
    val name: String = "",
    val classification: String = "",
    val designation: String = "",
    val average_height: String = "",
    val skin_colors: String = "",
    val hair_colors: String = "",
    val eye_colors: String = "",
    val average_lifespan: String = "",
    val homeworld: String = "",
    val language: String = "",
    val people: List<String> = emptyList(),
    val films: List<String> = emptyList(),
    val created: String = "",
    val edited: String = ""
)