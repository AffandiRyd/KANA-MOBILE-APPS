package com.example.kana_platform_mobile.feature.auth.data

import com.example.kana_platform_mobile.core.network.ApiEnvelope
import com.example.kana_platform_mobile.feature.auth.data.model.LoginData
import com.example.kana_platform_mobile.feature.auth.data.model.LoginRequest
import com.example.kana_platform_mobile.feature.auth.data.model.RegisterRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("api/auth/login") // Akan disesuaikan dengan endpoint asli
    suspend fun login(@Body request: LoginRequest): ApiEnvelope<LoginData>
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): ApiEnvelope<Any>
}