package com.example.weatherapp.core.data

import com.example.weatherapp.core.data.remote.WeatherApi

/**
 * Created by AidenChang on 2025/9/10
 */
object ApiProvider {
    private var env = ApiEnv.DEV
    val weatherApi by lazy { HttpClientFactory.createRetrofit(env).create(WeatherApi::class.java) }

    fun setEnv(env: ApiEnv) {
        this.env = env
    }
}