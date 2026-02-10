package com.wordcards.app.domain.usecase

import com.wordcards.app.domain.model.AuthResult
import com.wordcards.app.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case: регистрация пользователя.
 */
class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String,
        displayName: String? = null
    ): Result<AuthResult> = repository.register(email, password, displayName)
}
