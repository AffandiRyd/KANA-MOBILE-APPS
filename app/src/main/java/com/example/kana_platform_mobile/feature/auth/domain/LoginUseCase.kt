package com.example.kana_platform_mobile.feature.auth.domain

import com.example.kana_platform_mobile.core.network.ApiResult
import com.example.kana_platform_mobile.feature.auth.data.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(username: String, pass: String): ApiResult<String> {
        if (username.isBlank() || pass.isBlank()) {
            return ApiResult.Error("Username dan password harus diisi")
        }

        return repository.login(username, pass)
    }
}