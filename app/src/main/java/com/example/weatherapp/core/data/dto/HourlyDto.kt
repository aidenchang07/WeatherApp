package com.example.weatherapp.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class HourlyDto(
    val time: List<String>? = null,
    val temperature_2m: List<Double>? = null,
    val weathercode: List<Int>? = null,
    val relativehumidity_2m: List<Int>? = null,
    val windspeed_10m: List<Double>? = null,
    val pressure_msl: List<Double>? = null
)