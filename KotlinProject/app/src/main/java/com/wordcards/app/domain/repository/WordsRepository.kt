package com.wordcards.app.domain.repository

import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.model.WordInput

/**
 * Репозиторий слов (контракт для data слоя).
 */
interface WordsRepository {

    suspend fun getWords(): Result<List<Word>>
    suspend fun getWordById(id: Long): Result<Word>
    suspend fun createWord(input: WordInput): Result<Word>
    suspend fun updateWord(id: Long, input: WordInput): Result<Word>
    suspend fun deleteWord(id: Long): Result<Unit>
}
