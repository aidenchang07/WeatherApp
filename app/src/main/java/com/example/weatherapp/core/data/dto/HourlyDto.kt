package com.example.weatherapp.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class HourlyDto(
    val temperature_2m: List<Double>? = null,
    val time: List<String>? = null
)