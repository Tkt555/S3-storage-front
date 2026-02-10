package com.wordcards.app.domain.model

/**
 * Результат авторизации/регистрации.
 */
data class AuthResult(
    val token: String,
    val userId: Long,
    val email: String
)
