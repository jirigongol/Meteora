package com.jirigongol.meteora.data.repository

import com.jirigongol.meteora.data.mapper.toDomain
import com.jirigongol.meteora.data.remote.WeatherApi
import com.jirigongol.meteora.domain.model.WeatherData
import com.jirigongol.meteora.domain.repository.WeatherRepository

class WeatherRepositoryImpl(
    private val weatherApi: WeatherApi
) : WeatherRepository {

    override suspend fun getCurrentWeather(city: String): WeatherData {
        return weatherApi.getCurrentWeather(city).toDomain()
    }
}
