package com.wordcards.app.data.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO ответа авторизации/регистрации.
 */
data class AuthResponseDto(
    @SerializedName("token") val token: String,
    @SerializedName("userId") val userId: Long,
    @SerializedName("email") val email: String
)

/**
 * DTO запроса логина.
 */
data class LoginRequestDto(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

/**
 * DTO запроса регистрации.
 */
data class RegisterRequestDto(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("displayName") val displayName: String? = null
)
