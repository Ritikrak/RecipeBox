package com.example.recipebox.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipebox.auth.AuthErrorMapper
import com.example.recipebox.auth.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeAuthState().collect { user ->
                _uiState.update { current ->
                    current.copy(
                        isCheckingSession = false,
                        currentUser = user,
                    )
                }
            }
        }
    }

    fun onDisplayNameChange(value: String) {
        _uiState.update { it.copy(displayName = value, errorMessage = null) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, errorMessage = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, errorMessage = null) }
    }

    fun onConfirmPasswordChange(value: String) {
        _uiState.update { it.copy(confirmPassword = value, errorMessage = null) }
    }

    fun switchMode(mode: AuthMode) {
        _uiState.update {
            it.copy(
                mode = mode,
                password = "",
                confirmPassword = "",
                errorMessage = null,
                infoMessage = null,
            )
        }
    }

    fun login() {
        val state = _uiState.value
        val email = state.email.trim()
        val password = state.password

        val validationError = when {
            !isValidEmail(email) -> "Please enter a valid email address."
            password.isEmpty() -> "Please enter your password."
            else -> null
        }
        if (validationError != null) {
            _uiState.update { it.copy(errorMessage = validationError, infoMessage = null) }
            return
        }

        _uiState.update { it.copy(isSubmitting = true, errorMessage = null, infoMessage = null) }
        viewModelScope.launch {
            repository.login(email = email, password = password)
                .onSuccess { user ->
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            currentUser = user,
                            password = "",
                            confirmPassword = "",
                            errorMessage = null,
                            infoMessage = if (user.isEmailVerified) {
                                null
                            } else {
                                "Please verify your email address to continue."
                            },
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            errorMessage = AuthErrorMapper.toUserMessage(throwable),
                        )
                    }
                }
        }
    }

    fun register() {
        val state = _uiState.value
        val name = state.displayName.trim()
        val email = state.email.trim()
        val password = state.password
        val confirmPassword = state.confirmPassword

        val validationError = when {
            name.isEmpty() -> "Please enter your name."
            !isValidEmail(email) -> "Please enter a valid email address."
            password.length < 6 -> "Password must be at least 6 characters long."
            password != confirmPassword -> "Passwords do not match."
            else -> null
        }
        if (validationError != null) {
            _uiState.update { it.copy(errorMessage = validationError, infoMessage = null) }
            return
        }

        _uiState.update { it.copy(isSubmitting = true, errorMessage = null, infoMessage = null) }
        viewModelScope.launch {
            repository.register(displayName = name, email = email, password = password)
                .onSuccess { user ->
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            currentUser = user,
                            password = "",
                            confirmPassword = "",
                            errorMessage = null,
                            infoMessage = "Account created! We sent a verification link to ${user.email ?: email}.",
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            errorMessage = AuthErrorMapper.toUserMessage(throwable),
                        )
                    }
                }
        }
    }

    fun sendPasswordReset() {
        val email = _uiState.value.email.trim()
        if (!isValidEmail(email)) {
            _uiState.update {
                it.copy(errorMessage = "Please enter the email address for your account.", infoMessage = null)
            }
            return
        }

        _uiState.update { it.copy(isSubmitting = true, errorMessage = null, infoMessage = null) }
        viewModelScope.launch {
            repository.sendPasswordResetEmail(email)
                .onSuccess {
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            errorMessage = null,
                            infoMessage = "Password reset link sent to $email. Check your inbox.",
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            errorMessage = AuthErrorMapper.toUserMessage(throwable),
                        )
                    }
                }
        }
    }

    fun resendVerificationEmail() {
        _uiState.update { it.copy(isResendingVerification = true, errorMessage = null, infoMessage = null) }
        viewModelScope.launch {
            repository.sendEmailVerification()
                .onSuccess {
                    val target = _uiState.value.currentUser?.email ?: "your email"
                    _uiState.update {
                        it.copy(
                            isResendingVerification = false,
                            infoMessage = "Verification email sent to $target.",
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isResendingVerification = false,
                            errorMessage = AuthErrorMapper.toUserMessage(throwable),
                        )
                    }
                }
        }
    }

    fun checkEmailVerified() {
        _uiState.update { it.copy(isCheckingVerification = true, errorMessage = null, infoMessage = null) }
        viewModelScope.launch {
            repository.reloadCurrentUser()
                .onSuccess { user ->
                    _uiState.update {
                        it.copy(
                            isCheckingVerification = false,
                            currentUser = user,
                            infoMessage = if (user?.isEmailVerified == false) {
                                "Your email isn't verified yet. Please click the link in your inbox and try again."
                            } else {
                                null
                            },
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isCheckingVerification = false,
                            errorMessage = AuthErrorMapper.toUserMessage(throwable),
                        )
                    }
                }
        }
    }

    fun logout() {
        repository.logout()
        _uiState.update {
            AuthUiState(
                isCheckingSession = false,
                currentUser = null,
                mode = AuthMode.LOGIN,
                infoMessage = "You've been signed out.",
            )
        }
    }

    private fun isValidEmail(email: String): Boolean = EMAIL_REGEX.matches(email)

    private companion object {
        val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    }
}
