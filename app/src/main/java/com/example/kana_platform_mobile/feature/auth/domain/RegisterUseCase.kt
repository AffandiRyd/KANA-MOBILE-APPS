package com.example.kana_platform_mobile.feature.auth.domain

import com.example.kana_platform_mobile.core.network.ApiResult
import com.example.kana_platform_mobile.feature.auth.data.AuthRepository
import com.example.kana_platform_mobile.feature.auth.data.model.RegisterRequest
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(request: RegisterRequest): ApiResult<String> {
        if (request.password.length < 6) {
            return ApiResult.Error("Password minimal 6 karakter")
        }
        return repository.register(request)
    }
}