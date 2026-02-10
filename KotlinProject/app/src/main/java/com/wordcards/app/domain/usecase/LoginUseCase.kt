package com.wordcards.app.domain.usecase

import com.wordcards.app.domain.model.AuthResult
import com.wordcards.app.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case: вход в аккаунт.
 */
class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<AuthResult> =
        repository.login(email, password)
}
