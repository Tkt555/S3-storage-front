package com.wordcards.app.domain.model

/**
 * Доменная модель слова.
 */
data class Word(
    val id: Long,
    val english: String,
    val russian: String,
    val transcription: String? = null,
    val example: String? = null,
    val createdAt: String? = null
)

/**
 * Ввод данных для создания/редактирования слова.
 */
data class WordInput(
    val english: String,
    val russian: String,
    val transcription: String = "",
    val example: String = ""
)
