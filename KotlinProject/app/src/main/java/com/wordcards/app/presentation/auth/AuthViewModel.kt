package com.wordcards.app.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wordcards.app.data.local.SessionManager
import com.wordcards.app.domain.usecase.LoginUseCase
import com.wordcards.app.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state.asStateFlow()

    fun updateEmail(value: String) {
        _state.update {
            it.copy(email = value, emailError = null, error = null)
        }
    }

    fun updatePassword(value: String) {
        _state.update {
            it.copy(password = value, passwordError = null, error = null)
        }
    }

    fun updatePasswordConfirm(value: String) {
        _state.update {
            it.copy(passwordConfirm = value, passwordConfirmError = null, error = null)
        }
    }

    private fun emailValid(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun validateLogin(): Boolean {
        val s = _state.value
        var ok = true
        if (s.email.isBlank()) {
            _state.update { it.copy(emailError = "Enter email") }
            ok = false
        } else if (!emailValid(s.email)) {
            _state.update { it.copy(emailError = "Invalid email") }
            ok = false
        }
        if (s.password.isBlank()) {
            _state.update { it.copy(passwordError = "Enter password") }
            ok = false
        }
        return ok
    }

    fun validateRegister(): Boolean {
        val s = _state.value
        var ok = true
        if (s.email.isBlank()) {
            _state.update { it.copy(emailError = "Enter email") }
            ok = false
        } else if (!emailValid(s.email)) {
            _state.update { it.copy(emailError = "Invalid email") }
            ok = false
        }
        if (s.password.isBlank()) {
            _state.update { it.copy(passwordError = "Enter password") }
            ok = false
        } else if (s.password.length < 6) {
            _state.update { it.copy(passwordError = "At least 6 characters") }
            ok = false
        }
        if (s.password != s.passwordConfirm) {
            _state.update { it.copy(passwordConfirmError = "Passwords do not match") }
            ok = false
        }
        return ok
    }

    fun login(onSuccess: () -> Unit) {
        val s = _state.value
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            loginUseCase(s.email, s.password)
                .onSuccess { result ->
                    sessionManager.saveToken(result.token)
                    _state.update { it.copy(isLoading = false) }
                    onSuccess()
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = (e as? HttpException)?.message() ?: e.message ?: "Login failed"
                        )
                    }
                }
        }
    }

    fun register(onSuccess: () -> Unit) {
        val s = _state.value
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            registerUseCase(s.email, s.password, null)
                .onSuccess { result ->
                    sessionManager.saveToken(result.token)
                    _state.update { it.copy(isLoading = false) }
                    onSuccess()
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = (e as? HttpException)?.message() ?: e.message ?: "Registration failed"
                        )
                    }
                }
        }
    }
}
