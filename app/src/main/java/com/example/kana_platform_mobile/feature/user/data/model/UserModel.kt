package com.example.kana_platform_mobile.feature.user.data.model

import com.squareup.moshi.Json

data class User(
    @Json(name = "first_name") val firstName:String,
    @Json(name = "last_name") val lastName:String,
    @Json(name = "username") val username:String,
    @Json(name = "phone_number") val phoneNumber:String?,
    @Json(name = "email") val email:String,
    @Json(name = "address") val address:String?,
    @Json(name = "follower") val follower:String,
    @Json(name = "following") val following:String,
)

data class UpdateProfileRequest(
    @Json(name = "first_name") val firstName:String?,
    @Json(name = "last_name") val lastName:String?,
    @Json(name = "username") val username:String?,
    @Json(name = "phone_number") val phoneNumber:String?,
    @Json(name = "address") val address:String?
)

data class UpdatePasswordRequest(
    @Json(name = "old_password") val oldPassword:String,
    @Json(name = "mew_password") val newPassword:String
)

data class UpgradeToSellerRequest(
    @Json(name = "shop_name") val shopName: String,
    @Json(name = "address") val address: String
)

