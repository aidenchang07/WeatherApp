package com.example.weatherapp.app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.example.weatherapp.features.weather.presentation.WeatherFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                addToBackStack(WeatherFragment::class.simpleName)
                replace(
                    android.R.id.content,
                    WeatherFragment()
                )
            }
        }
    }
}