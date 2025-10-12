package com.example.weatherapp.core.data.mapper

import com.example.weatherapp.core.data.dto.HourlyDto
import com.example.weatherapp.core.data.dto.WeatherDto
import com.example.weatherapp.core.domain.model.WeatherData
import com.example.weatherapp.core.domain.model.WeatherInfo
import com.example.weatherapp.core.domain.model.WeatherType
import java.time.Duration
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Created by AidenChang on 2025/9/11
 */
fun HourlyDto.toDomain(): Map<String, List<WeatherData>> {
    val times = time ?: emptyList()
    val temps = temperature_2m ?: emptyList()
    val codes = weathercode ?: emptyList()
    val humids = relativehumidity_2m ?: emptyList()
    val winds = windspeed_10m ?: emptyList()
    val pressures = pressure_msl ?: emptyList()

    val minSizes = listOf(
        times.size, temps.size, codes.size, humids.size, winds.size, pressures.size
    ).min()

    val hourlyData = List(minSizes) { i ->
        val time = LocalDateTime.parse(times[i], DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        WeatherData(
            time = time,
            temperatureCelsius = temps[i],
            pressure = pressures[i],
            windSpeed = winds[i],
            humidity = humids[i],
            weatherType = WeatherType.fromWMO(codes[i])
        )
    }

    return hourlyData.groupBy { it.time.toLocalDate().toString() }
}

fun WeatherDto.toDomain(): WeatherInfo {
    val perDay = hourly?.toDomain() ?: emptyMap()
    val now = LocalDateTime.now()
    val all = perDay.values.flatten() // 僅取整列值
    val min = all.minByOrNull { weatherData ->
        Duration.between(weatherData.time, now).abs()
    }

    return WeatherInfo(
        weatherDataPerDay = perDay,
        currentWeatherData = min
    )
}