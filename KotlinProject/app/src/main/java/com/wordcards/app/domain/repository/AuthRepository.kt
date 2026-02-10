package com.wordcards.app.domain.repository

import com.wordcards.app.domain.model.AuthResult

/**
 * Репозиторий авторизации (контракт для data слоя).
 */
interface AuthRepository {

    suspend fun login(email: String, password: String): Result<AuthResult>
    suspend fun register(email: String, password: String, displayName: String?): Result<AuthResult>
}
