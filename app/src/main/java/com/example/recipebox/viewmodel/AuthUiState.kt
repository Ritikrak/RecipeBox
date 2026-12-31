package com.example.recipebox.viewmodel

import com.example.recipebox.auth.AuthUser

enum class AuthMode {
    LOGIN,
    REGISTER,
    FORGOT_PASSWORD,
}

data class AuthUiState(
    val isCheckingSession: Boolean = true,
    val currentUser: AuthUser? = null,
    val mode: AuthMode = AuthMode.LOGIN,
    val displayName: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isSubmitting: Boolean = false,
    val isCheckingVerification: Boolean = false,
    val isResendingVerification: Boolean = false,
    val errorMessage: String? = null,
    val infoMessage: String? = null,
)
