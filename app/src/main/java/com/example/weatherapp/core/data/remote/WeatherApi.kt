package com.example.weatherapp.core.data.remote

import com.example.weatherapp.core.data.dto.WeatherDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Created by AidenChang on 2025/9/10
 */
interface WeatherApi {

    @GET("v1/forecast?hourly=temperature_2m,weathercode,relativehumidity_2m,windspeed_10m,pressure_msl")
    suspend fun getWeatherData(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
    ): WeatherDto
}