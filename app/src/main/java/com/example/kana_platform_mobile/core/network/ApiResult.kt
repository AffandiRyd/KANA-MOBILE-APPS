package com.example.kana_platform_mobile.core.network

data class ApiEnvelope<T>(
    val status: Boolean,
    val message: String,
    val data: T? = null
)

sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String) : ApiResult<Nothing>()
}