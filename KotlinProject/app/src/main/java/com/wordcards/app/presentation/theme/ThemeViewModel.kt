package com.wordcards.app.presentation.theme

import androidx.lifecycle.ViewModel
import com.wordcards.app.data.local.ThemePreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/** ViewModel для темы приложения (activity-scoped). */
@HiltViewModel
class ThemeViewModel @Inject constructor(
    private val themePreferences: ThemePreferences
) : ViewModel() {

    private val _darkTheme = MutableStateFlow(themePreferences.isDarkTheme())
    val darkTheme: StateFlow<Boolean> = _darkTheme.asStateFlow()

    fun setDarkTheme(enabled: Boolean) {
        themePreferences.setDarkTheme(enabled)
        _darkTheme.update { enabled }
    }
}
