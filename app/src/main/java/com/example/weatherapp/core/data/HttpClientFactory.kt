package com.example.weatherapp.core.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Created by AidenChang on 2025/9/10
 */
object HttpClientFactory {
    fun createRetrofit(env: ApiEnv): Retrofit {
        return Retrofit.Builder()
            .baseUrl(env.baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}