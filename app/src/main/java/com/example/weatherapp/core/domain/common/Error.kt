package com.example.weatherapp.core.domain.common

import java.net.UnknownHostException
import java.nio.channels.UnresolvedAddressException

/**
 * Created by AidenChang on 2025/10/12
 */
interface Error

sealed interface NetworkError : Error {
    data object BadRequest : NetworkError // 400
    data object Unauthorized : NetworkError // 401
    data object NotFound : NetworkError // 404
    data object Conflict : NetworkError // 409
    data object PayloadTooLarge : NetworkError // 413
    data object TooManyRequests : NetworkError // 429
    data class ServerError(val code: Int? = null) : NetworkError // 500 ~ 599
    data class Unknown(val code: Int? = null) : NetworkError // Unknown

    // 連線層級
    data object Unreachable : NetworkError
    data object DNSFailed : NetworkError
}

fun Int.toNetworkError(): NetworkError {
    return when (this) {
        400 -> NetworkError.BadRequest
        401 -> NetworkError.Unauthorized
        404 -> NetworkError.NotFound
        409 -> NetworkError.Conflict
        413 -> NetworkError.PayloadTooLarge
        429 -> NetworkError.TooManyRequests
        in 500..599 -> NetworkError.ServerError(this)
        else -> NetworkError.Unknown(this)
    }
}

fun Throwable.toAppError(): NetworkError {
    return when (this) {
        is UnknownHostException,
        is UnresolvedAddressException -> NetworkError.DNSFailed
        else -> NetworkError.Unreachable
    }
}

sealed interface LocalError : Error {
    object DiskFull : LocalError
    object NoData : LocalError
}