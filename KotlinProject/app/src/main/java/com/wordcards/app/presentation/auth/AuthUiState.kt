package com.wordcards.app.presentation.auth

/**
 * Состояние экранов авторизации (логин/регистрация).
 */
data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val passwordConfirm: String = "",
    val isLoading: Boolean = false,
    val emailError: String? = null,
    val passwordError: String? = null,
    val passwordConfirmError: String? = null,
    val error: String? = null
)
