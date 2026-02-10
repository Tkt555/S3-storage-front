package com.wordcards.app.presentation.addword

import com.wordcards.app.domain.model.Word

/**
 * Состояние экрана добавления слова (форма, загрузка, успех, ошибка).
 */
data class AddWordUiState(
    val english: String = "",
    val russian: String = "",
    val transcription: String = "",
    val example: String = "",
    val isLoading: Boolean = false,
    val createdWord: Word? = null,
    val error: String? = null
)
