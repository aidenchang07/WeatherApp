package com.example.weatherapp.core.domain.repo

import com.example.weatherapp.core.domain.model.WeatherInfo

/**
 * Created by AidenChang on 2025/9/11
 */
interface WeatherRepository {
    suspend fun getWeatherData(
        latitude: Double,
        longitude: Double
    ): Result<WeatherInfo>
}