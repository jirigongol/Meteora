package com.jirigongol.meteora.domain.model

data class WeatherData(
    val temperature: Int,
    val description: String,
    val humidity: Int,
    val windSpeed: Int
)
