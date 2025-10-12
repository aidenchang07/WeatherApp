package com.example.weatherapp.core.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class HourlyUnitsDto(
    val temperature_2m: String?,
    val time: String?
)