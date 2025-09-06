package com.recipe.data.utils

sealed class NetworkStatus<T>(
    val data: T? = null,
    val errorMessage: String? = null,
    val errorCode: Int? = null
) {
    class Success<T>(data: T?) : NetworkStatus<T>(data)
    class Error<T>(errorMessage: String?, errorCode: Int? = null, data: T? = null) :
        NetworkStatus<T>(data, errorMessage, errorCode)

    class Loading<T>(data: T? = null) : NetworkStatus<T>(data)
}