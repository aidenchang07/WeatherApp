package com.example.weatherapp.core.domain.model

/**
 * Created by AidenChang on 2025/9/11
 */
data class WeatherInfo(
    val weatherDataPerDay: Map<String, List<WeatherData>>,
    val currentWeatherData: WeatherData?
)