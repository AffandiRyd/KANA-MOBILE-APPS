package com.example.kana_platform_mobile.feature.auth.data.model

import com.squareup.moshi.Json

data class LoginRequest(
    @Json(name = "username") val username: String,
    @Json(name = "password") val password: String
)

data class RegisterRequest(
    @Json(name = "first_name") val firstName:String,
    @Json(name = "last_name") val lastName:String,
    @Json(name = "username") val username:String,
    @Json(name = "phone_number") val phoneNumber:String,
    @Json(name = "email") val email:String,
    @Json(name = "password") val password:String,
)

data class LoginData(
    @Json(name = "token") val token: String
)