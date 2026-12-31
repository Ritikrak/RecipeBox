package com.example.recipebox.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipebox.auth.AuthUser
import com.example.recipebox.ui.theme.RecipeAccent
import com.example.recipebox.ui.theme.RecipeBoxTheme
import com.example.recipebox.ui.theme.RecipeCanvas
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipeMutedInk
import com.example.recipebox.ui.theme.RecipePeach

@Composable
fun EmailVerificationScreen(
    user: AuthUser,
    isCheckingVerification: Boolean,
    isResendingVerification: Boolean,
    errorMessage: String?,
    infoMessage: String?,
    onCheckVerifiedClick: () -> Unit,
    onResendClick: () -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(24.dp),
        contentAlignment = Alignment.Center,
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
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(RecipePeach),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Filled.MarkEmailRead,
                        contentDescription = null,
                        tint = RecipeInk,
                        modifier = Modifier.size(32.dp),
                    )
                }
                Text(
                    text = "Verify your email",
                    color = RecipeInk,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 16.dp),
                )
                Text(
                    text = "We sent a verification link to:",
                    color = RecipeMutedInk,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp),
                )
                Text(
                    text = user.email ?: "your email address",
                    color = RecipeInk,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp),
                )
                Text(
                    text = "Open the link in your inbox, then tap the button below to enter RecipeBox.",
                    color = RecipeMutedInk,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 10.dp),
                )

                if (errorMessage != null) {
                    AuthStatusBanner(
                        message = errorMessage,
                        isError = true,
                        modifier = Modifier.padding(top = 18.dp),
                    )
                } else if (infoMessage != null) {
                    AuthStatusBanner(
                        message = infoMessage,
                        isError = false,
                        modifier = Modifier.padding(top = 18.dp),
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = onCheckVerifiedClick,
                    enabled = !isCheckingVerification && !isResendingVerification,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RecipeAccent,
                        contentColor = Color.White,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                ) {
                    if (isCheckingVerification) {
                        CircularProgressIndicator(
                            color = Color.White,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                    }
                    Text("I've verified my email", fontWeight = FontWeight.SemiBold)
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onResendClick,
                    enabled = !isCheckingVerification && !isResendingVerification,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, RecipeAccent),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = RecipeAccent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                ) {
                    if (isResendingVerification) {
                        CircularProgressIndicator(
                            color = RecipeAccent,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                    }
                    Text("Resend verification email", fontWeight = FontWeight.SemiBold)
                }

                Spacer(modifier = Modifier.height(12.dp))

                TextButton(
                    onClick = onLogoutClick,
                    colors = ButtonDefaults.textButtonColors(contentColor = RecipeMutedInk),
                ) {
                    Text("Use a different account")
                }
            }
        }
    }
}

@Preview(name = "Email Verification", widthDp = 412, heightDp = 760)
@Composable
private fun EmailVerificationPreview() {
    RecipeBoxTheme {
        EmailVerificationScreen(
            user = AuthUser(
                uid = "sample-uid",
                email = "baker@example.com",
                displayName = "Alex",
                isEmailVerified = false,
            ),
            isCheckingVerification = false,
            isResendingVerification = false,
            errorMessage = null,
            infoMessage = "Account created! Check your inbox to verify your email.",
            onCheckVerifiedClick = {},
            onResendClick = {},
            onLogoutClick = {},
        )
    }
}
