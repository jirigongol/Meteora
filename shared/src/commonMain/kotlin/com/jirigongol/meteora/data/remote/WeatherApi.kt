package com.jirigongol.meteora.data.remote

import com.jirigongol.meteora.data.remote.dto.CurrentWeatherDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class WeatherApi(
    private val client: HttpClient
) {

    suspend fun getCurrentWeather(city: String): CurrentWeatherDto {
        return client.get(
            "https://api.openweathermap.org/data/2.5/weather"
        ) {
            parameter("q", city)
            parameter("appid", WeatherApiConfig.apiKey)
            parameter("units", "metric")
            parameter("lang", "cs")
        }.body()
    }
}
