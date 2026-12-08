package com.jirigongol.meteora.presentation.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WeatherScreen(
    uiState: WeatherUiState,
    onRefresh: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        WeatherHeader()

        Spacer(modifier = Modifier.height(48.dp))

        CurrentWeather(
            city = uiState.city,
            temperature = uiState.temperature,
            description = uiState.description
        )

        Spacer(modifier = Modifier.height(32.dp))

        WeatherDetails(
            humidity = uiState.humidity,
            windSpeed = uiState.windSpeed
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onRefresh,
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (uiState.isLoading) "Aktualizuji..." else "Aktualizovat počasí"
            )
        }
    }
}



@Composable
private fun WeatherHeader() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Meteora",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Text("Počasí jednoduše")
    }
}

@Composable
private fun CurrentWeather(
    city: String,
    temperature: Int,
    description: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = city,
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "$temperature °C",
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold
        )

        Text(description)
    }
}

@Composable
private fun WeatherDetails(
    humidity: Int,
    windSpeed: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Text("Vlhkost $humidity %")
        Text("Vítr $windSpeed km/h")
    }
}

@Composable
private fun RefreshButton(
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Aktualizovat počasí")
    }
}

@Preview
@Composable
fun WeatherScreenPreview() {
    MaterialTheme {
        WeatherScreen(
            uiState = WeatherUiState(),
            onRefresh = {}
        )
    }
}
