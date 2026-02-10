package com.wordcards.app.domain.usecase

import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.model.WordInput
import com.wordcards.app.domain.repository.WordsRepository
import javax.inject.Inject

/**
 * Use case: создание нового слова.
 */
class CreateWordUseCase @Inject constructor(
    private val repository: WordsRepository
) {
    suspend operator fun invoke(input: WordInput): Result<Word> = repository.createWord(input)
}
