package com.example.weatherapp.core.domain.model

import java.time.LocalDateTime

/**
 * Created by AidenChang on 2025/9/11
 */
data class WeatherData(
    val time: LocalDateTime,
    val temperatureCelsius: Double,
    val pressure: Double,
    val windSpeed: Double,
    val humidity: Double,
    val weatherType: WeatherType
)
