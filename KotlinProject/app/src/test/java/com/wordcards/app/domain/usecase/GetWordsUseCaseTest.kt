package com.wordcards.app.domain.usecase

import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.repository.WordsRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetWordsUseCaseTest {

    private val repository: WordsRepository = mockk()
    private val useCase = GetWordsUseCase(repository)

    @Test
    fun invoke_returns_success_list_from_repository() = runTest {
        val words = listOf(
            Word(1L, "hello", "привет", "həˈloʊ", null, null),
            Word(2L, "world", "мир", null, null, null)
        )
        coEvery { repository.getWords() } returns Result.success(words)

        val result = useCase()

        assertEquals(Result.success(words), result)
        assertEquals(2, result.getOrNull()?.size)
        assertEquals("hello", result.getOrNull()?.get(0)?.english)
    }

    @Test
    fun invoke_returns_failure_when_repository_fails() = runTest {
        val error = Exception("Network error")
        coEvery { repository.getWords() } returns Result.failure(error)

        val result = useCase()

        assertEquals(true, result.isFailure)
        assertEquals(error, result.exceptionOrNull())
    }
}
