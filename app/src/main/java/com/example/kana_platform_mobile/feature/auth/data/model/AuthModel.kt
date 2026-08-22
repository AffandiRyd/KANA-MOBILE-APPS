package com.example.kana_platform_mobile.feature.auth.data.model

import com.squareup.moshi.Json

data class LoginRequest(
    @Json(name = "username") val username: String,
    @Json(name = "password") val password: String
)

data class LoginData(
    @Json(name = "token") val token: String
)