package com.wordcards.app.presentation.profile

import androidx.lifecycle.ViewModel
import com.wordcards.app.data.local.SessionManager
import com.wordcards.app.data.local.ThemePreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val sessionManager: SessionManager,
    private val themePreferences: ThemePreferences
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state.asStateFlow()

    init {
        _state.update {
            it.copy(
                isLoggedIn = sessionManager.isLoggedIn(),
                isDarkTheme = themePreferences.isDarkTheme()
            )
        }
    }

    fun setEmail(email: String?) {
        _state.update { it.copy(email = email) }
    }

    fun setDarkTheme(enabled: Boolean) {
        themePreferences.setDarkTheme(enabled)
        _state.update { it.copy(isDarkTheme = enabled) }
    }

    fun logout() {
        sessionManager.clearToken()
        _state.update { it.copy(isLoggedIn = false) }
    }
}
