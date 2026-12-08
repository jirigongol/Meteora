package com.jirigongol.meteora.presentation.weather

data class WeatherUiState(
    val city: String = "Frýdek-Místek",
    val temperature: Int = 18,
    val description: String = "Částečně oblačno",
    val humidity: Int = 65,
    val windSpeed: Int = 12,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
