package com.wordcards.app.data.repository

import com.wordcards.app.data.api.AuthApi
import com.wordcards.app.data.dto.LoginRequestDto
import com.wordcards.app.data.dto.RegisterRequestDto
import com.wordcards.app.domain.model.AuthResult
import com.wordcards.app.domain.repository.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Реализация репозитория авторизации. Вызовы API, обработка ошибок.
 */
class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<AuthResult> = withContext(Dispatchers.IO) {
        runCatching {
            val response = api.login(LoginRequestDto(email = email, password = password))
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    Result.success(
                        AuthResult(
                            token = body.token,
                            userId = body.userId,
                            email = body.email
                        )
                    )
                } ?: Result.failure(NullPointerException("Empty body"))
            } else {
                Result.failure(HttpException(response))
            }
        }.getOrElse { e ->
            when (e) {
                is HttpException -> Result.failure(e)
                is IOException -> Result.failure(e)
                else -> Result.failure(e)
            }
        }
    }

    override suspend fun register(
        email: String,
        password: String,
        displayName: String?
    ): Result<AuthResult> = withContext(Dispatchers.IO) {
        runCatching {
            val response = api.register(
                RegisterRequestDto(email = email, password = password, displayName = displayName)
            )
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    Result.success(
                        AuthResult(
                            token = body.token,
                            userId = body.userId,
                            email = body.email
                        )
                    )
                } ?: Result.failure(NullPointerException("Empty body"))
            } else {
                Result.failure(HttpException(response))
            }
        }.getOrElse { e ->
            when (e) {
                is HttpException -> Result.failure(e)
                is IOException -> Result.failure(e)
                else -> Result.failure(e)
            }
        }
    }
}
