package com.jirigongol.meteora.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CurrentWeatherDto(
    val name: String,
    val main: MainDto,
    val weather: List<WeatherDescriptionDto>,
    val wind: WindDto
)

@Serializable
data class MainDto(
    val temp: Double,
    val humidity: Int
)

@Serializable
data class WeatherDescriptionDto(
    val description: String
)

@Serializable
data class WindDto(
    val speed: Double
)
