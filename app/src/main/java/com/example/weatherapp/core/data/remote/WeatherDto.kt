package com.example.weatherapp.core.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    val latitude: Double?,
    val longitude: Double?,
    val generationtime_ms: Double?,
    val utc_offset_seconds: Int?,
    val timezone: String?,
    val timezone_abbreviation: String?,
    val elevation: Double?,
    val hourly_units: HourlyUnitsDto?,
    val hourly: HourlyDto?
)