package com.jirigongol.meteora.app.di

import com.jirigongol.meteora.data.repository.FakeWeatherRepository
import com.jirigongol.meteora.domain.repository.WeatherRepository
import com.jirigongol.meteora.domain.usecase.GetCurrentWeatherUseCase
import com.jirigongol.meteora.presentation.weather.WeatherViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<WeatherRepository> {
        FakeWeatherRepository()
    }

    factory {
        GetCurrentWeatherUseCase(get())
    }

    viewModel {
        WeatherViewModel(get())
    }
}
