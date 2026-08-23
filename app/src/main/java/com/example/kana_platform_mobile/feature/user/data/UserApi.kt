package com.example.kana_platform_mobile.feature.user.data

import com.example.kana_platform_mobile.core.network.ApiEnvelope
import com.example.kana_platform_mobile.feature.user.data.model.UpdatePasswordRequest
import com.example.kana_platform_mobile.feature.user.data.model.UpdateProfileRequest
import com.example.kana_platform_mobile.feature.user.data.model.UpgradeToSellerRequest
import com.example.kana_platform_mobile.feature.user.data.model.User
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

interface UserApi {
    @GET("api/user/profile/{username}")
    suspend fun getProfile(@Path("username") username: String): ApiEnvelope<User>
    @PATCH("api/user/profile")
    suspend fun updateProfile(@Body request: UpdateProfileRequest): ApiEnvelope<Any>
    @PUT("api/user/profile/password")
    suspend fun updatePassword(@Body request: UpdatePasswordRequest): ApiEnvelope<Any>
    @Multipart
    @POST("api/user/profile/photo")
    suspend fun updatePhoto(@Part image: MultipartBody.Part): ApiEnvelope<Any>
    @POST("api/user/upgrade")
    suspend fun upgradeToSeller(@Body request: UpgradeToSellerRequest): ApiEnvelope<Any>
    @POST("api/user/{id}/follow")
    suspend fun followUser(@Path("id") id: String): ApiEnvelope<Any>
    @POST("api/user/{id}/unfollow")
    suspend fun unfollowUser(@Path("id") id: String): ApiEnvelope<Any>
}