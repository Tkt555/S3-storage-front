package com.wordcards.app.data.api

import com.wordcards.app.data.dto.WordDto
import com.wordcards.app.data.dto.WordRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * API для работы со словами (Spring backend).
 */
interface WordsApi {

    @GET("words")
    suspend fun getWords(
        @Header("Authorization") token: String?
    ): Response<List<WordDto>>

    @GET("words/{id}")
    suspend fun getWordById(
        @Header("Authorization") token: String?,
        @Path("id") id: Long
    ): Response<WordDto>

    @POST("words")
    suspend fun createWord(
        @Header("Authorization") token: String?,
        @Body body: WordRequestDto
    ): Response<WordDto>

    @PUT("words/{id}")
    suspend fun updateWord(
        @Header("Authorization") token: String?,
        @Path("id") id: Long,
        @Body body: WordRequestDto
    ): Response<WordDto>

    @DELETE("words/{id}")
    suspend fun deleteWord(
        @Header("Authorization") token: String?,
        @Path("id") id: Long
    ): Response<Unit>
}
