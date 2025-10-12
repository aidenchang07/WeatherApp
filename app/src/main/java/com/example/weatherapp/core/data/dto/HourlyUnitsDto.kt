package com.example.weatherapp.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class HourlyUnitsDto(
    val time: String? = null,
    val temperature_2m: String? = null,
    val weathercode: String? = null,
    val relativehumidity_2m: String? = null,
    val windspeed_10m: String? = null,
    val pressure_msl: String? = null
)