package com.example.weatherapp.core.domain.common

/**
 * Created by AidenChang on 2025/9/11
 */
sealed class Result<out T> {
    data class Success<T : Any>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
}