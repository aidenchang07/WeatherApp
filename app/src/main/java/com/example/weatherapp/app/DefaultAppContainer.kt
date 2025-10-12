package com.example.weatherapp.app

import com.example.weatherapp.core.data.ApiProvider
import com.example.weatherapp.core.data.repo.WeatherRepositoryImpl
import com.example.weatherapp.core.domain.repo.WeatherRepository

/**
 * Created by AidenChang on 2025/10/13
 */
class DefaultAppContainer : AppContainer {
    override val weatherRepository: WeatherRepository by lazy {
        WeatherRepositoryImpl(ApiProvider.weatherApi)
    }
}