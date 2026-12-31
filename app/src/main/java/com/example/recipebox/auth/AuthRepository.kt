package com.example.recipebox.auth

import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class AuthRepository(
    private val authProvider: () -> FirebaseAuth = { FirebaseAuth.getInstance() },
) {
    private val auth: FirebaseAuth
        get() = authProvider()

    val currentUser: AuthUser?
        get() = runCatching { auth.currentUser?.toAuthUser() }.getOrNull()

    fun observeAuthState(): Flow<AuthUser?> = callbackFlow {
        val firebaseAuth = runCatching { auth }.getOrElse {
            trySend(null)
            close()
            return@callbackFlow
        }
        val listener = FirebaseAuth.AuthStateListener { instance ->
            trySend(instance.currentUser?.toAuthUser())
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    suspend fun login(email: String, password: String): Result<AuthUser> = runCatching {
        val result = auth.signInWithEmailAndPassword(email.trim(), password).awaitResult()
        val user = result.user ?: error("Unable to sign in. Please try again.")
        runCatching { user.reload().awaitResult() }
        user.toAuthUser()
    }

    suspend fun register(
        displayName: String,
        email: String,
        password: String,
    ): Result<AuthUser> = runCatching {
        val result = auth.createUserWithEmailAndPassword(email.trim(), password).awaitResult()
        val user = result.user ?: error("Unable to create account. Please try again.")
        val trimmedName = displayName.trim()
        if (trimmedName.isNotEmpty()) {
            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(trimmedName)
                .build()
            runCatching { user.updateProfile(profileUpdates).awaitResult() }
        }
        runCatching { user.sendEmailVerification().awaitResult() }
        runCatching { user.reload().awaitResult() }
        user.toAuthUser()
    }

    suspend fun sendEmailVerification(): Result<Unit> = runCatching {
        val user = auth.currentUser ?: error("Please sign in first.")
        user.sendEmailVerification().awaitResult()
    }

    suspend fun reloadCurrentUser(): Result<AuthUser?> = runCatching {
        val user = auth.currentUser ?: return@runCatching null
        user.reload().awaitResult()
        auth.currentUser?.toAuthUser()
    }

    suspend fun sendPasswordResetEmail(email: String): Result<Unit> = runCatching {
        auth.sendPasswordResetEmail(email.trim()).awaitResult()
    }

    fun logout() {
        runCatching { auth.signOut() }
    }

    private fun FirebaseUser.toAuthUser(): AuthUser = AuthUser(
        uid = uid,
        email = email,
        displayName = displayName?.takeIf { it.isNotBlank() },
        isEmailVerified = isEmailVerified,
    )

    private suspend fun <T> Task<T>.awaitResult(): T = suspendCancellableCoroutine { continuation ->
        addOnSuccessListener { value ->
            if (continuation.isActive) continuation.resume(value)
        }
        addOnFailureListener { exception ->
            if (continuation.isActive) continuation.resumeWithException(exception)
        }
        addOnCanceledListener {
            continuation.cancel()
        }
    }
}
