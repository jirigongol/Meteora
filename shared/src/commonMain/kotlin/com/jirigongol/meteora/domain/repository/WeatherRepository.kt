package com.jirigongol.meteora.domain.repository

import com.jirigongol.meteora.domain.model.WeatherData

interface WeatherRepository {
    suspend fun getCurrentWeather(city: String): WeatherData
}
