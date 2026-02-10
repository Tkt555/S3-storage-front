package com.wordcards.app.presentation.words

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.usecase.DeleteWordUseCase
import com.wordcards.app.domain.usecase.GetWordsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class WordsViewModel @Inject constructor(
    private val getWordsUseCase: GetWordsUseCase,
    private val deleteWordUseCase: DeleteWordUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(WordsUiState())
    val state: StateFlow<WordsUiState> = _state.asStateFlow()

    init {
        loadWords()
    }

    fun loadWords() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            getWordsUseCase()
                .onSuccess { list ->
                    _state.update {
                        it.copy(words = list, isLoading = false, error = null)
                    }
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = (e as? HttpException)?.message() ?: e.message ?: "Unknown error"
                        )
                    }
                }
        }
    }

    fun deleteWord(word: Word) {
        viewModelScope.launch {
            deleteWordUseCase(word.id)
                .onSuccess { loadWords() }
                .onFailure { e ->
                    _state.update {
                        it.copy(error = (e as? HttpException)?.message() ?: e.message)
                    }
                }
        }
    }

    fun clearError() {
        _state.update { it.copy(error = null) }
    }
}
