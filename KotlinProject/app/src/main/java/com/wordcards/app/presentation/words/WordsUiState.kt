package com.wordcards.app.presentation.words

import com.wordcards.app.domain.model.Word

/**
 * Состояние экрана списка слов (загрузка, успех, ошибка).
 */
data class WordsUiState(
    val words: List<Word> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
