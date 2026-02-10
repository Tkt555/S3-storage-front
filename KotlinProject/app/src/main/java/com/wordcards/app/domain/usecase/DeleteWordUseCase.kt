package com.wordcards.app.domain.usecase

import com.wordcards.app.domain.repository.WordsRepository
import javax.inject.Inject

/**
 * Use case: удаление слова.
 */
class DeleteWordUseCase @Inject constructor(
    private val repository: WordsRepository
) {
    suspend operator fun invoke(id: Long): Result<Unit> = repository.deleteWord(id)
}
