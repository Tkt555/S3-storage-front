package com.wordcards.app.presentation.words

import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.usecase.DeleteWordUseCase
import com.wordcards.app.domain.usecase.GetWordsUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WordsViewModelTest {

    private lateinit var getWordsUseCase: GetWordsUseCase
    private lateinit var deleteWordUseCase: DeleteWordUseCase
    private lateinit var viewModel: WordsViewModel

    @Before
    fun setup() {
        getWordsUseCase = mockk()
        deleteWordUseCase = mockk()
        viewModel = WordsViewModel(getWordsUseCase, deleteWordUseCase)
    }

    @Test
    fun loadWords_success_updates_state() = runTest(UnconfinedTestDispatcher()) {
        val words = listOf(Word(1L, "test", "тест", null, null, null))
        coEvery { getWordsUseCase() } returns Result.success(words)

        viewModel.loadWords()
        val state = viewModel.state.first()

        assertEquals(words, state.words)
        assertEquals(false, state.isLoading)
        assertEquals(null, state.error)
    }

    @Test
    fun loadWords_failure_sets_error() = runTest(UnconfinedTestDispatcher()) {
        coEvery { getWordsUseCase() } returns Result.failure(RuntimeException("Error"))

        viewModel.loadWords()
        val state = viewModel.state.first()

        assertTrue(state.words.isEmpty())
        assertEquals(false, state.isLoading)
        assertTrue(state.error != null)
    }
}
