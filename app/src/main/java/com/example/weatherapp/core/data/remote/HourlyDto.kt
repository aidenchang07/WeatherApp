package com.example.weatherapp.core.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class HourlyDto(
    val temperature_2m: List<Double>?,
    val time: List<String>?
)