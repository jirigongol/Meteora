package com.jirigongol.meteora.presentation.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jirigongol.meteora.domain.usecase.GetCurrentWeatherUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val getCurrentWeather: GetCurrentWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState = _uiState.asStateFlow()

    fun refreshWeather() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null)
            }

            try {
                val weather = getCurrentWeather(_uiState.value.city)

                _uiState.update {
                    it.copy(
                        temperature = weather.temperature,
                        description = weather.description,
                        humidity = weather.humidity,
                        windSpeed = weather.windSpeed,
                        isLoading = false
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Nepodařilo se načíst počasí"
                    )
                }
            }
        }
    }
}
