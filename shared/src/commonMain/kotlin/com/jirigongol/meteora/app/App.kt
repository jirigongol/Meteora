package com.jirigongol.meteora.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.jirigongol.meteora.app.di.appModule
import com.jirigongol.meteora.presentation.weather.WeatherRoute
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration

@Composable
fun App() {
    KoinApplication(
        configuration = koinConfiguration {
            modules(appModule)
        }
    ) {
        MaterialTheme {
            WeatherRoute()
        }
    }
}
