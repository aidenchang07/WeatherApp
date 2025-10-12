package com.example.weatherapp.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    val hourly: HourlyDto? = null
)