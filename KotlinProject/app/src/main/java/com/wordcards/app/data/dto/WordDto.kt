package com.wordcards.app.data.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO для слова с сервера.
 */
data class WordDto(
    @SerializedName("id") val id: Long,
    @SerializedName("english") val english: String,
    @SerializedName("russian") val russian: String,
    @SerializedName("transcription") val transcription: String? = null,
    @SerializedName("example") val example: String? = null,
    @SerializedName("createdAt") val createdAt: String? = null
)

/**
 * DTO для создания/обновления слова.
 */
data class WordRequestDto(
    @SerializedName("english") val english: String,
    @SerializedName("russian") val russian: String,
    @SerializedName("transcription") val transcription: String? = null,
    @SerializedName("example") val example: String? = null
)
