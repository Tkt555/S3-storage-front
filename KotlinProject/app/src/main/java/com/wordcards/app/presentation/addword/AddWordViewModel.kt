package com.wordcards.app.presentation.addword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wordcards.app.domain.model.WordInput
import com.wordcards.app.domain.usecase.CreateWordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class AddWordViewModel @Inject constructor(
    private val createWordUseCase: CreateWordUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AddWordUiState())
    val state: StateFlow<AddWordUiState> = _state.asStateFlow()

    fun updateEnglish(value: String) {
        _state.update { it.copy(english = value, error = null) }
    }

    fun updateRussian(value: String) {
        _state.update { it.copy(russian = value, error = null) }
    }

    fun updateTranscription(value: String) {
        _state.update { it.copy(transcription = value) }
    }

    fun updateExample(value: String) {
        _state.update { it.copy(example = value) }
    }

    fun submit() {
        val s = _state.value
        val input = WordInput(
            english = s.english.trim(),
            russian = s.russian.trim(),
            transcription = s.transcription.trim(),
            example = s.example.trim()
        )
        if (input.english.isBlank() || input.russian.isBlank()) {
            _state.update { it.copy(error = "Fill in English and Russian") }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            createWordUseCase(input)
                .onSuccess { word ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            createdWord = word,
                            english = "",
                            russian = "",
                            transcription = "",
                            example = ""
                        )
                    }
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = (e as? HttpException)?.message() ?: e.message ?: "Failed to create"
                        )
                    }
                }
        }
    }

    fun clearCreated() {
        _state.update { it.copy(createdWord = null) }
    }

    fun clearError() {
        _state.update { it.copy(error = null) }
    }
}
