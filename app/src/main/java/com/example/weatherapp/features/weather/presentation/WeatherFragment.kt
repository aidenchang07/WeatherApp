package com.example.weatherapp.features.weather.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.fragment.compose.content
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Created by AidenChang on 2025/10/13
 */
class WeatherFragment : Fragment() {
    private val viewModel: WeatherViewModel by viewModels { WeatherViewModel.Factory }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = content {
        val state by viewModel.state.collectAsStateWithLifecycle()
        WeatherScreen(state)
    }
}