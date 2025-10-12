package com.example.weatherapp.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    val latitude: Double? = null,
    val longitude: Double? = null,
    val generationtime_ms: Double? = null,
    val utc_offset_seconds: Int? = null,
    val timezone: String? = null,
    val timezone_abbreviation: String? = null,
    val elevation: Double? = null,
    val hourly_units: HourlyUnitsDto? = null,
    val hourly: HourlyDto? = null
)