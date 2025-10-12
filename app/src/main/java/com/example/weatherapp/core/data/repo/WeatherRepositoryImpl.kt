package com.example.weatherapp.core.data.repo

import com.example.weatherapp.core.data.mapper.toDomain
import com.example.weatherapp.core.data.remote.WeatherApi
import com.example.weatherapp.core.domain.model.WeatherInfo
import com.example.weatherapp.core.domain.repo.WeatherRepository

/**
 * Created by AidenChang on 2025/10/13
 */
class WeatherRepositoryImpl(
    private val weatherApi: WeatherApi
) : WeatherRepository {
    override suspend fun getWeatherData(
        latitude: Double,
        longitude: Double
    ): Result<WeatherInfo> {
        return try {
            val weatherInfo = weatherApi.getWeatherData(latitude, longitude).toDomain()
            Result.success(weatherInfo)
        } catch (e: Exception) {
            Result.failure(Exception(e.message ?: "An unknown error occurred."))
        }
    }
}