package com.recipe.data.api

import com.recipe.data.utils.CONNECT_EXCEPTION
import com.recipe.data.utils.NetworkStatus
import com.recipe.data.utils.SOCKET_TIME_OUT_EXCEPTION
import com.recipe.data.utils.UNKNOWN_HOST_EXCEPTION
import com.recipe.data.utils.UNKNOWN_NETWORK_EXCEPTION
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import retrofit2.Response
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException


suspend fun <T : Any, R> safeApiCall(
    call: suspend () -> Response<T>,
    result: (T) -> R
): NetworkStatus<R> {
    return withContext(Dispatchers.IO) {
        try {
            val response = call()
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    NetworkStatus.Success(result(body))
                } ?: NetworkStatus.Error("Response body is null", response.code())
            } else {
                NetworkStatus.Error(response.message(), response.code())
            }
        } catch (e: Exception) {
            when (e) {
                is ConnectException -> NetworkStatus.Error(CONNECT_EXCEPTION)
                is UnknownHostException -> NetworkStatus.Error(UNKNOWN_HOST_EXCEPTION)
                is SocketTimeoutException -> NetworkStatus.Error(SOCKET_TIME_OUT_EXCEPTION)
                is HttpException -> NetworkStatus.Error("HTTP error: ${e.code()}", e.code())
                else -> NetworkStatus.Error(e.message ?: UNKNOWN_NETWORK_EXCEPTION)
            }
        }
    }
}