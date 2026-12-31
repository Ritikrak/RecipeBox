package com.example.recipebox.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipebox.ui.theme.RecipeAccent
import com.example.recipebox.ui.theme.RecipeBoxTheme
import com.example.recipebox.ui.theme.RecipeCanvas
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipeMutedInk
import com.example.recipebox.ui.theme.RecipePeach
import com.example.recipebox.viewmodel.AuthMode
import com.example.recipebox.viewmodel.AuthUiState

@Composable
fun AuthScreen(
    state: AuthUiState,
    onDisplayNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onModeChange: (AuthMode) -> Unit,
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
    onResetPasswordClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    var passwordVisible by remember(state.mode) { mutableStateOf(false) }
    var confirmPasswordVisible by remember(state.mode) { mutableStateOf(false) }

    val heading = when (state.mode) {
        AuthMode.LOGIN -> "Welcome back"
        AuthMode.REGISTER -> "Create your account"
        AuthMode.FORGOT_PASSWORD -> "Reset your password"
    }
    val subtitle = when (state.mode) {
        AuthMode.LOGIN -> "Sign in to access your saved desserts and recipes."
        AuthMode.REGISTER -> "Join RecipeBox to keep your favourite bakes safe."
        AuthMode.FORGOT_PASSWORD -> "Enter your email and we'll send you a reset link."
    }
    val primaryActionLabel = when (state.mode) {
        AuthMode.LOGIN -> "Sign in"
        AuthMode.REGISTER -> "Create account"
        AuthMode.FORGOT_PASSWORD -> "Send reset link"
    }
    val primaryAction = when (state.mode) {
        AuthMode.LOGIN -> onLoginClick
        AuthMode.REGISTER -> onRegisterClick
        AuthMode.FORGOT_PASSWORD -> onResetPasswordClick
    }

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        focusedBorderColor = RecipeAccent,
        unfocusedBorderColor = RecipeMutedInk,
        focusedLeadingIconColor = RecipeAccent,
        unfocusedLeadingIconColor = RecipeMutedInk,
        focusedTrailingIconColor = RecipeMutedInk,
        unfocusedTrailingIconColor = RecipeMutedInk,
        focusedLabelColor = RecipeAccent,
        unfocusedLabelColor = RecipeMutedInk,
        focusedTextColor = RecipeInk,
        unfocusedTextColor = RecipeInk,
        cursorColor = RecipeAccent,
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 460.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                border = BorderStroke(1.dp, RecipePeach),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(RecipePeach),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.BakeryDining,
                            contentDescription = null,
                            tint = RecipeInk,
                            modifier = Modifier.size(30.dp),
                        )
                    }
                    Text(
                        text = "RECIPEBOX",
                        color = RecipeAccent,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.6.sp,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                    Text(
                        text = heading,
                        color = RecipeInk,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp),
                    )
                    Text(
                        text = subtitle,
                        color = RecipeMutedInk,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 6.dp),
                    )

                    if (state.errorMessage != null) {
                        AuthStatusBanner(
                            message = state.errorMessage,
                            isError = true,
                            modifier = Modifier.padding(top = 18.dp),
                        )
                    } else if (state.infoMessage != null) {
                        AuthStatusBanner(
                            message = state.infoMessage,
                            isError = false,
                            modifier = Modifier.padding(top = 18.dp),
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        if (state.mode == AuthMode.REGISTER) {
                            OutlinedTextField(
                                value = state.displayName,
                                onValueChange = onDisplayNameChange,
                                label = { Text("Full name") },
                                leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                                singleLine = true,
                                shape = MaterialTheme.shapes.large,
                                colors = textFieldColors,
                                enabled = !state.isSubmitting,
                                keyboardOptions = KeyboardOptions(
                                    capitalization = KeyboardCapitalization.Words,
                                    imeAction = ImeAction.Next,
                                ),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        OutlinedTextField(
                            value = state.email,
                            onValueChange = onEmailChange,
                            label = { Text("Email address") },
                            leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                            singleLine = true,
                            shape = MaterialTheme.shapes.large,
                            colors = textFieldColors,
                            enabled = !state.isSubmitting,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                                imeAction = if (state.mode == AuthMode.FORGOT_PASSWORD) {
                                    ImeAction.Done
                                } else {
                                    ImeAction.Next
                                },
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    if (state.mode == AuthMode.FORGOT_PASSWORD) {
                                        focusManager.clearFocus()
                                        onResetPasswordClick()
                                    }
                                },
                            ),
                            modifier = Modifier.fillMaxWidth(),
                        )

                        if (state.mode != AuthMode.FORGOT_PASSWORD) {
                            OutlinedTextField(
                                value = state.password,
                                onValueChange = onPasswordChange,
                                label = { Text("Password") },
                                leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
                                trailingIcon = {
                                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                        Icon(
                                            imageVector = if (passwordVisible) {
                                                Icons.Filled.VisibilityOff
                                            } else {
                                                Icons.Filled.Visibility
                                            },
                                            contentDescription = if (passwordVisible) {
                                                "Hide password"
                                            } else {
                                                "Show password"
                                            },
                                        )
                                    }
                                },
                                visualTransformation = if (passwordVisible) {
                                    VisualTransformation.None
                                } else {
                                    PasswordVisualTransformation()
                                },
                                singleLine = true,
                                shape = MaterialTheme.shapes.large,
                                colors = textFieldColors,
                                enabled = !state.isSubmitting,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Password,
                                    imeAction = if (state.mode == AuthMode.REGISTER) {
                                        ImeAction.Next
                                    } else {
                                        ImeAction.Done
                                    },
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        if (state.mode == AuthMode.LOGIN) {
                                            focusManager.clearFocus()
                                            onLoginClick()
                                        }
                                    },
                                ),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        if (state.mode == AuthMode.REGISTER) {
                            OutlinedTextField(
                                value = state.confirmPassword,
                                onValueChange = onConfirmPasswordChange,
                                label = { Text("Confirm password") },
                                leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
                                trailingIcon = {
                                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                        Icon(
                                            imageVector = if (confirmPasswordVisible) {
                                                Icons.Filled.VisibilityOff
                                            } else {
                                                Icons.Filled.Visibility
                                            },
                                            contentDescription = if (confirmPasswordVisible) {
                                                "Hide password"
                                            } else {
                                                "Show password"
                                            },
                                        )
                                    }
                                },
                                visualTransformation = if (confirmPasswordVisible) {
                                    VisualTransformation.None
                                } else {
                                    PasswordVisualTransformation()
                                },
                                singleLine = true,
                                shape = MaterialTheme.shapes.large,
                                colors = textFieldColors,
                                enabled = !state.isSubmitting,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Password,
                                    imeAction = ImeAction.Done,
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        focusManager.clearFocus()
                                        onRegisterClick()
                                    },
                                ),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }

                    if (state.mode == AuthMode.LOGIN) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            horizontalArrangement = Arrangement.End,
                        ) {
                            TextButton(
                                onClick = { onModeChange(AuthMode.FORGOT_PASSWORD) },
                                enabled = !state.isSubmitting,
                                colors = ButtonDefaults.textButtonColors(contentColor = RecipeAccent),
                            ) {
                                Text("Forgot password?")
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.height(18.dp))
                    }

                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            primaryAction()
                        },
                        enabled = !state.isSubmitting,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RecipeAccent,
                            contentColor = Color.White,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                    ) {
                        if (state.isSubmitting) {
                            CircularProgressIndicator(
                                color = Color.White,
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                        }
                        Text(
                            text = primaryActionLabel,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    when (state.mode) {
                        AuthMode.LOGIN -> Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "New here?",
                                color = RecipeMutedInk,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            TextButton(
                                onClick = { onModeChange(AuthMode.REGISTER) },
                                enabled = !state.isSubmitting,
                                colors = ButtonDefaults.textButtonColors(contentColor = RecipeAccent),
                            ) {
                                Text("Create an account", fontWeight = FontWeight.SemiBold)
                            }
                        }
                        AuthMode.REGISTER -> Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Already have an account?",
                                color = RecipeMutedInk,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            TextButton(
                                onClick = { onModeChange(AuthMode.LOGIN) },
                                enabled = !state.isSubmitting,
                                colors = ButtonDefaults.textButtonColors(contentColor = RecipeAccent),
                            ) {
                                Text("Sign in", fontWeight = FontWeight.SemiBold)
                            }
                        }
                        AuthMode.FORGOT_PASSWORD -> TextButton(
                            onClick = { onModeChange(AuthMode.LOGIN) },
                            enabled = !state.isSubmitting,
                            colors = ButtonDefaults.textButtonColors(contentColor = RecipeAccent),
                        ) {
                            Text("Back to sign in", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun AuthStatusBanner(
    message: String,
    isError: Boolean,
    modifier: Modifier = Modifier,
) {
    val containerColor = if (isError) Color(0xFFFDECE8) else RecipePeach
    val contentColor = if (isError) Color(0xFF8C2F1C) else RecipeInk
    val icon = if (isError) Icons.Filled.ErrorOutline else Icons.Filled.CheckCircle

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        border = BorderStroke(1.dp, contentColor.copy(alpha = 0.25f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier
                    .padding(top = 1.dp)
                    .size(18.dp),
            )
            Text(
                text = message,
                color = contentColor,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Preview(name = "Auth Login", widthDp = 412, heightDp = 820)
@Composable
private fun AuthLoginPreview() {
    RecipeBoxTheme {
        AuthScreen(
            state = AuthUiState(isCheckingSession = false, mode = AuthMode.LOGIN),
            onDisplayNameChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onConfirmPasswordChange = {},
            onModeChange = {},
            onLoginClick = {},
            onRegisterClick = {},
            onResetPasswordClick = {},
        )
    }
}

@Preview(name = "Auth Register", widthDp = 412, heightDp = 860)
@Composable
private fun AuthRegisterPreview() {
    RecipeBoxTheme {
        AuthScreen(
            state = AuthUiState(
                isCheckingSession = false,
                mode = AuthMode.REGISTER,
                errorMessage = "Passwords do not match.",
            ),
            onDisplayNameChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onConfirmPasswordChange = {},
            onModeChange = {},
            onLoginClick = {},
            onRegisterClick = {},
            onResetPasswordClick = {},
        )
    }
}

@Preview(name = "Auth Forgot Password", widthDp = 412, heightDp = 700)
@Composable
private fun AuthForgotPasswordPreview() {
    RecipeBoxTheme {
        AuthScreen(
            state = AuthUiState(
                isCheckingSession = false,
                mode = AuthMode.FORGOT_PASSWORD,
                infoMessage = "Password reset link sent. Check your inbox.",
            ),
            onDisplayNameChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onConfirmPasswordChange = {},
            onModeChange = {},
            onLoginClick = {},
            onRegisterClick = {},
            onResetPasswordClick = {},
        )
    }
}
