package com.example.weatherapp.app

import android.app.Application

/**
 * Created by AidenChang on 2025/10/13
 */
class MyApp : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}