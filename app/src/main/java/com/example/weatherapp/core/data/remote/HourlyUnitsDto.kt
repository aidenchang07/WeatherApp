package com.example.weatherapp.core.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class HourlyUnitsDto(
    val temperature_2m: String?,
    val time: String?
)