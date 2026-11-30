package com.closera.app.ui.screens.auth

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AlternateEmail
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.closera.app.ui.components.AdaptiveContentContainer
import com.closera.app.ui.components.BackendPendingBanner
import com.closera.app.ui.components.CloseraPrimaryButton
import com.closera.app.ui.components.CloseraTextField
import com.closera.app.ui.components.CloseraTopBar
import com.closera.app.ui.viewmodel.CreateAccountUiState
import com.closera.app.ui.viewmodel.LoginUiState
import com.closera.app.ui.viewmodel.ValidationError
import com.example.R

@Composable
fun LoginScreen(
    state: LoginUiState,
    onIdentifierChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onNavigateToCreateAccount: () -> Unit,
    onNavigateBack: () -> Unit,
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        topBar = {
            CloseraTopBar(
                title = stringResource(R.string.action_sign_in),
                onNavigateBack = onNavigateBack,
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        AdaptiveContentContainer(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = stringResource(R.string.login_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = stringResource(R.string.login_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                AnimatedVisibility(visible = state.backendNotConnected) {
                    BackendPendingBanner(
                        title = stringResource(R.string.backend_pending_title),
                        body = stringResource(R.string.backend_pending_auth_body),
                    )
                }

                CloseraTextField(
                    value = state.identifier,
                    onValueChange = onIdentifierChange,
                    label = stringResource(R.string.login_identifier_label),
                    placeholder = stringResource(R.string.login_identifier_placeholder),
                    leadingIcon = Icons.Outlined.AlternateEmail,
                    errorText = state.identifierError.toErrorText(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next,
                    ),
                    testTag = "login_identifier_input",
                )

                CloseraTextField(
                    value = state.password,
                    onValueChange = onPasswordChange,
                    label = stringResource(R.string.login_password_label),
                    leadingIcon = Icons.Outlined.Lock,
                    errorText = state.passwordError.toErrorText(),
                    isPassword = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done,
                    ),
                    keyboardActions = KeyboardActions(onDone = { onSubmitClick() }),
                    testTag = "login_password_input",
                )

                Text(
                    text = stringResource(R.string.login_forgot_password_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer(modifier = Modifier.height(8.dp))

                CloseraPrimaryButton(
                    text = stringResource(R.string.action_sign_in),
                    onClick = onSubmitClick,
                    enabled = !state.isSubmitting,
                    testTag = "login_submit_button",
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.login_no_account_prompt),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    TextButton(
                        onClick = onNavigateToCreateAccount,
                        modifier = Modifier.testTag("login_go_register_button"),
                    ) {
                        Text(text = stringResource(R.string.action_create_account))
                    }
                }
            }
        }
    }
}

@Composable
fun CreateAccountScreen(
    state: CreateAccountUiState,
    onDisplayNameChange: (String) -> Unit,
    onIdentifierChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onNavigateBack: () -> Unit,
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        topBar = {
            CloseraTopBar(
                title = stringResource(R.string.action_create_account),
                onNavigateBack = onNavigateBack,
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        AdaptiveContentContainer(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = stringResource(R.string.register_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = stringResource(R.string.register_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                AnimatedVisibility(visible = state.backendNotConnected) {
                    BackendPendingBanner(
                        title = stringResource(R.string.backend_pending_title),
                        body = stringResource(R.string.backend_pending_auth_body),
                    )
                }

                CloseraTextField(
                    value = state.displayName,
                    onValueChange = onDisplayNameChange,
                    label = stringResource(R.string.register_display_name_label),
                    placeholder = stringResource(R.string.register_display_name_placeholder),
                    leadingIcon = Icons.Outlined.Badge,
                    errorText = state.displayNameError.toErrorText(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    testTag = "register_display_name_input",
                )

                CloseraTextField(
                    value = state.identifier,
                    onValueChange = onIdentifierChange,
                    label = stringResource(R.string.register_identifier_label),
                    placeholder = stringResource(R.string.login_identifier_placeholder),
                    leadingIcon = Icons.Outlined.AlternateEmail,
                    errorText = state.identifierError.toErrorText(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next,
                    ),
                    testTag = "register_identifier_input",
                )

                CloseraTextField(
                    value = state.password,
                    onValueChange = onPasswordChange,
                    label = stringResource(R.string.register_password_label),
                    leadingIcon = Icons.Outlined.Lock,
                    errorText = state.passwordError.toErrorText(),
                    isPassword = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Next,
                    ),
                    testTag = "register_password_input",
                )

                CloseraTextField(
                    value = state.confirmPassword,
                    onValueChange = onConfirmPasswordChange,
                    label = stringResource(R.string.register_confirm_password_label),
                    leadingIcon = Icons.Outlined.Lock,
                    errorText = state.confirmPasswordError.toErrorText(),
                    isPassword = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done,
                    ),
                    keyboardActions = KeyboardActions(onDone = { onSubmitClick() }),
                    testTag = "register_confirm_password_input",
                )

                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = stringResource(R.string.register_security_promise),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                CloseraPrimaryButton(
                    text = stringResource(R.string.action_create_account),
                    onClick = onSubmitClick,
                    enabled = !state.isSubmitting,
                    testTag = "register_submit_button",
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.register_has_account_prompt),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    TextButton(
                        onClick = onNavigateToLogin,
                        modifier = Modifier.testTag("register_go_login_button"),
                    ) {
                        Text(text = stringResource(R.string.action_sign_in))
                    }
                }
            }
        }
    }
}

@Composable
private fun ValidationError?.toErrorText(): String? = when (this) {
    null -> null
    ValidationError.REQUIRED -> stringResource(R.string.error_field_required)
    ValidationError.INVALID_IDENTIFIER -> stringResource(R.string.error_identifier_invalid)
    ValidationError.PASSWORD_TOO_SHORT -> stringResource(R.string.error_password_too_short)
    ValidationError.PASSWORDS_MISMATCH -> stringResource(R.string.error_passwords_mismatch)
}
