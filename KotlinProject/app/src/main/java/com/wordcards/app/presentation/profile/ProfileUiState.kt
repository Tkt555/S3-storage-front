package com.wordcards.app.presentation.profile

/**
 * Состояние экрана профиля/настроек (статический экран + тема).
 */
data class ProfileUiState(
    val email: String? = null,
    val isDarkTheme: Boolean = false,
    val isLoggedIn: Boolean = false
)
