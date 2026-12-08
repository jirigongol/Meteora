package com.jirigongol.meteora.app.di

import com.jirigongol.meteora.data.remote.WeatherApi
import com.jirigongol.meteora.data.remote.createHttpClient
import com.jirigongol.meteora.data.repository.WeatherRepositoryImpl
import com.jirigongol.meteora.domain.repository.WeatherRepository
import com.jirigongol.meteora.domain.usecase.GetCurrentWeatherUseCase
import com.jirigongol.meteora.presentation.weather.WeatherViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { createHttpClient() }
    single { WeatherApi(get()) }

    single<WeatherRepository> {
        WeatherRepositoryImpl(get())
    }

    factory {
        GetCurrentWeatherUseCase(get())
    }

    viewModel {
        WeatherViewModel(get())
    }
}
