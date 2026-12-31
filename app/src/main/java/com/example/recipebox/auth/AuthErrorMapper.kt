package com.example.recipebox.auth

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

object AuthErrorMapper {
    fun toUserMessage(throwable: Throwable): String {
        return when (throwable) {
            is FirebaseAuthWeakPasswordException ->
                "Please choose a stronger password (at least 6 characters)."
            is FirebaseAuthUserCollisionException ->
                "An account with this email already exists. Try signing in instead."
            is FirebaseAuthInvalidUserException -> when (throwable.errorCode) {
                "ERROR_USER_DISABLED" -> "This account has been disabled. Please contact support."
                else -> "No account was found for that email address."
            }
            is FirebaseAuthInvalidCredentialsException -> when (throwable.errorCode) {
                "ERROR_INVALID_EMAIL" -> "Please enter a valid email address."
                "ERROR_WRONG_PASSWORD", "ERROR_INVALID_CREDENTIAL" ->
                    "Incorrect email or password. Please check your details and try again."
                else -> "Invalid sign-in credentials. Please try again."
            }
            is FirebaseTooManyRequestsException ->
                "Too many attempts. Please wait a moment and try again."
            is FirebaseNetworkException ->
                "No internet connection. Please check your network and try again."
            is FirebaseAuthException -> when (throwable.errorCode) {
                "ERROR_EMAIL_ALREADY_IN_USE" ->
                    "An account with this email already exists. Try signing in instead."
                "ERROR_INVALID_EMAIL" -> "Please enter a valid email address."
                "ERROR_WRONG_PASSWORD", "ERROR_INVALID_CREDENTIAL" ->
                    "Incorrect email or password. Please check your details and try again."
                "ERROR_USER_NOT_FOUND" -> "No account was found for that email address."
                "ERROR_USER_DISABLED" -> "This account has been disabled. Please contact support."
                "ERROR_WEAK_PASSWORD" ->
                    "Please choose a stronger password (at least 6 characters)."
                "ERROR_TOO_MANY_REQUESTS" ->
                    "Too many attempts. Please wait a moment and try again."
                "ERROR_OPERATION_NOT_ALLOWED" ->
                    "Email/password sign-in isn't enabled in Firebase yet."
                "ERROR_REQUIRES_RECENT_LOGIN" ->
                    "Please sign in again to complete this action."
                "ERROR_NETWORK_REQUEST_FAILED" ->
                    "No internet connection. Please check your network and try again."
                else -> throwable.localizedMessage ?: "Authentication failed. Please try again."
            }
            is IllegalStateException -> {
                val msg = throwable.message.orEmpty()
                if (msg.contains("FirebaseApp is not initialized", ignoreCase = true)) {
                    "Firebase isn't connected yet. Place google-services.json in app/ and rebuild the app."
                } else {
                    msg.ifBlank { "Firebase isn't configured yet. Add google-services.json and try again." }
                }
            }
            else -> throwable.localizedMessage ?: "Something went wrong. Please try again."
        }
    }
}
