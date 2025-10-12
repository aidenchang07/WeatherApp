package com.example.weatherapp.features.weather.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

/**
 * Created by AidenChang on 2025/10/13
 */
@Composable
fun WeatherScreen(state: WeatherUiState) {
    // TODO: 待建立UI
}

@Preview(showBackground = true)
@Composable
fun WeatherScreenPreview() {
    WeatherScreen(
        state = WeatherUiState()
    )
}