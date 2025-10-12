package com.example.weatherapp.features.weather.presentation

import com.example.weatherapp.core.domain.model.WeatherInfo

/**
 * Created by AidenChang on 2025/10/13
 */
data class WeatherUiState(
    val isLoading: Boolean = true,
    val weatherInfo: WeatherInfo? = null,
    val error: String? = null
)
