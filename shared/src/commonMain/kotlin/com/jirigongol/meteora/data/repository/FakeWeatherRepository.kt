package com.jirigongol.meteora.data.repository

import com.jirigongol.meteora.domain.model.WeatherData
import com.jirigongol.meteora.domain.repository.WeatherRepository
import kotlinx.coroutines.delay

class FakeWeatherRepository : WeatherRepository {

    override suspend fun getCurrentWeather(city: String): WeatherData {
        delay(1000)

        return WeatherData(
            temperature = 23,
            description = "Jasno",
            humidity = 50,
            windSpeed = 8
        )
    }
}
