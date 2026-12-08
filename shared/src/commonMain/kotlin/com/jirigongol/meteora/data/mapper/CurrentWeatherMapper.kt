package com.jirigongol.meteora.data.mapper

import com.jirigongol.meteora.data.remote.dto.CurrentWeatherDto
import com.jirigongol.meteora.domain.model.WeatherData
import kotlin.math.roundToInt

fun CurrentWeatherDto.toDomain(): WeatherData {
    return WeatherData(
        temperature = main.temp.roundToInt(),
        description = weather.firstOrNull()?.description ?: "Neznámé",
        humidity = main.humidity,
        windSpeed = wind.speed.roundToInt()
    )
}
