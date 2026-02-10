package com.wordcards.app.data.api

import com.wordcards.app.data.dto.AuthResponseDto
import com.wordcards.app.data.dto.LoginRequestDto
import com.wordcards.app.data.dto.RegisterRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * API авторизации и регистрации.
 */
interface AuthApi {

    @POST("auth/login")
    suspend fun login(@Body body: LoginRequestDto): Response<AuthResponseDto>

    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequestDto): Response<AuthResponseDto>
}
