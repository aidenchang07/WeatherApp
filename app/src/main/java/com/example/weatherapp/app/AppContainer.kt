package com.example.weatherapp.app

import com.example.weatherapp.core.domain.repo.WeatherRepository

/**
 * Created by AidenChang on 2025/10/13
 */
interface AppContainer {
    val weatherRepository: WeatherRepository
}