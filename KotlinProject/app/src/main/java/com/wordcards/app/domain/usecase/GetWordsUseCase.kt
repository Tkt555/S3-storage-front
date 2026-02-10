package com.wordcards.app.domain.usecase

import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.repository.WordsRepository
import javax.inject.Inject

/**
 * Use case: получение списка слов.
 */
class GetWordsUseCase @Inject constructor(
    private val repository: WordsRepository
) {
    suspend operator fun invoke(): Result<List<Word>> = repository.getWords()
}
