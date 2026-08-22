package com.example.kana_platform_mobile.feature.auth.data

import com.example.kana_platform_mobile.core.network.ApiResult
import com.example.kana_platform_mobile.feature.auth.data.model.LoginRequest
import com.example.kana_platform_mobile.feature.auth.data.model.RegisterRequest
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

interface AuthRepository {
    suspend fun login(username: String, password: String): ApiResult<String>
    suspend fun register(registerRequest: RegisterRequest): ApiResult<String>
}

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(username: String, password: String): ApiResult<String> {
        return try {
            val response = api.login(LoginRequest(username, password))
            if (response.status && response.data != null) {
                ApiResult.Success(response.data.token)
            } else {
                ApiResult.Error(response.message)
            }
        } catch (e: HttpException) {
            ApiResult.Error("Gagal login: ${e.message()}")
        } catch (e: IOException) {
            ApiResult.Error("Tidak ada koneksi internet")
        }
    }

    override suspend fun register(registerRequest: RegisterRequest): ApiResult<String> {
        return try {
            val response = api.register(registerRequest)
            if (response.status) {
                ApiResult.Success(response.message)
            } else {
                ApiResult.Error(response.message)
            }
        } catch (e: HttpException) {
            ApiResult.Error("Gagal register: ${e.message()}")
        } catch (e: IOException) {
            ApiResult.Error("Tidak ada koneksi internet")
        }
    }
}