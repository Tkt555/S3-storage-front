package com.wordcards.app.data.repository

import com.wordcards.app.data.api.WordsApi
import com.wordcards.app.data.mapper.WordMapper.toDomain
import com.wordcards.app.data.mapper.WordMapper.toRequestDto
import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.model.WordInput
import com.wordcards.app.domain.repository.WordsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Реализация репозитория слов. Работа с API, маппинг DTO -> Domain, обработка ошибок.
 */
class WordsRepositoryImpl @Inject constructor(
    private val api: WordsApi,
    private val tokenProvider: () -> String?
) : WordsRepository {

    override suspend fun getWords(): Result<List<Word>> = withContext(Dispatchers.IO) {
        runCatching {
            val response = api.getWords("Bearer ${tokenProvider()}")
            if (response.isSuccessful) {
                Result.success((response.body() ?: emptyList()).toDomain())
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

    override suspend fun getWordById(id: Long): Result<Word> = withContext(Dispatchers.IO) {
        runCatching {
            val response = api.getWordById("Bearer ${tokenProvider()}", id)
            if (response.isSuccessful) {
                response.body()?.toDomain()?.let { Result.success(it) }
                    ?: Result.failure(NullPointerException("Empty body"))
            } else {
                Result.failure(HttpException(response))
            }
        }.getOrElse { Result.failure(it) }
    }

    override suspend fun createWord(input: WordInput): Result<Word> = withContext(Dispatchers.IO) {
        runCatching {
            val response = api.createWord("Bearer ${tokenProvider()}", input.toRequestDto())
            if (response.isSuccessful) {
                response.body()?.toDomain()?.let { Result.success(it) }
                    ?: Result.failure(NullPointerException("Empty body"))
            } else {
                Result.failure(HttpException(response))
            }
        }.getOrElse { Result.failure(it) }
    }

    override suspend fun updateWord(id: Long, input: WordInput): Result<Word> = withContext(Dispatchers.IO) {
        runCatching {
            val response = api.updateWord("Bearer ${tokenProvider()}", id, input.toRequestDto())
            if (response.isSuccessful) {
                response.body()?.toDomain()?.let { Result.success(it) }
                    ?: Result.failure(NullPointerException("Empty body"))
            } else {
                Result.failure(HttpException(response))
            }
        }.getOrElse { Result.failure(it) }
    }

    override suspend fun deleteWord(id: Long): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val response = api.deleteWord("Bearer ${tokenProvider()}", id)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(HttpException(response))
        }.getOrElse { Result.failure(it) }
    }
}
