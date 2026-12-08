package com.jirigongol.meteora.domain.usecase

import com.jirigongol.meteora.domain.model.WeatherData
import com.jirigongol.meteora.domain.repository.WeatherRepository

class GetCurrentWeatherUseCase(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(city: String): WeatherData {
        return repository.getCurrentWeather(city)
    }
}
