package com.example.kana_platform_mobile.feature.auth.data

import com.example.kana_platform_mobile.core.network.ApiResult
import com.example.kana_platform_mobile.feature.auth.data.model.LoginRequest
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

interface AuthRepository {
    suspend fun login(username: String, password: String): ApiResult<String>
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
            ApiResult.Error("Nggak ada koneksi internet")
        }
    }
}