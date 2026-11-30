package com.closera.app.ui.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.closera.app.domain.model.BackendResult
import com.closera.app.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class ValidationError {
    REQUIRED,
    INVALID_IDENTIFIER,
    PASSWORD_TOO_SHORT,
    PASSWORDS_MISMATCH,
}

data class LoginUiState(
    val identifier: String = "",
    val password: String = "",
    val identifierError: ValidationError? = null,
    val passwordError: ValidationError? = null,
    val isSubmitting: Boolean = false,
    val backendNotConnected: Boolean = false,
)

data class CreateAccountUiState(
    val displayName: String = "",
    val identifier: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val displayNameError: ValidationError? = null,
    val identifierError: ValidationError? = null,
    val passwordError: ValidationError? = null,
    val confirmPasswordError: ValidationError? = null,
    val isSubmitting: Boolean = false,
    val backendNotConnected: Boolean = false,
)

class AuthViewModel(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _loginState = MutableStateFlow(LoginUiState())
    val loginState: StateFlow<LoginUiState> = _loginState.asStateFlow()

    private val _createAccountState = MutableStateFlow(CreateAccountUiState())
    val createAccountState: StateFlow<CreateAccountUiState> = _createAccountState.asStateFlow()

    fun onLoginIdentifierChange(value: String) {
        _loginState.update {
            it.copy(identifier = value, identifierError = null, backendNotConnected = false)
        }
    }

    fun onLoginPasswordChange(value: String) {
        _loginState.update {
            it.copy(password = value, passwordError = null, backendNotConnected = false)
        }
    }

    fun submitLogin() {
        val current = _loginState.value
        val idError = validateIdentifier(current.identifier)
        val pwError = when {
            current.password.isBlank() -> ValidationError.REQUIRED
            current.password.length < MIN_PASSWORD_LENGTH -> ValidationError.PASSWORD_TOO_SHORT
            else -> null
        }
        if (idError != null || pwError != null) {
            _loginState.update { it.copy(identifierError = idError, passwordError = pwError) }
            return
        }

        viewModelScope.launch {
            _loginState.update { it.copy(isSubmitting = true, backendNotConnected = false) }
            val passwordChars = current.password.toCharArray()
            val result = authRepository.signIn(current.identifier.trim(), passwordChars)
            _loginState.update {
                it.copy(
                    isSubmitting = false,
                    backendNotConnected = result is BackendResult.NotConfigured,
                )
            }
        }
    }

    fun onDisplayNameChange(value: String) {
        _createAccountState.update {
            it.copy(displayName = value, displayNameError = null, backendNotConnected = false)
        }
    }

    fun onRegisterIdentifierChange(value: String) {
        _createAccountState.update {
            it.copy(identifier = value, identifierError = null, backendNotConnected = false)
        }
    }

    fun onRegisterPasswordChange(value: String) {
        _createAccountState.update {
            it.copy(password = value, passwordError = null, backendNotConnected = false)
        }
    }

    fun onConfirmPasswordChange(value: String) {
        _createAccountState.update {
            it.copy(confirmPassword = value, confirmPasswordError = null, backendNotConnected = false)
        }
    }

    fun submitCreateAccount() {
        val current = _createAccountState.value
        val nameError = if (current.displayName.isBlank()) ValidationError.REQUIRED else null
        val idError = validateIdentifier(current.identifier)
        val pwError = when {
            current.password.isBlank() -> ValidationError.REQUIRED
            current.password.length < MIN_PASSWORD_LENGTH -> ValidationError.PASSWORD_TOO_SHORT
            else -> null
        }
        val confirmError = when {
            current.confirmPassword.isBlank() -> ValidationError.REQUIRED
            current.confirmPassword != current.password -> ValidationError.PASSWORDS_MISMATCH
            else -> null
        }

        if (nameError != null || idError != null || pwError != null || confirmError != null) {
            _createAccountState.update {
                it.copy(
                    displayNameError = nameError,
                    identifierError = idError,
                    passwordError = pwError,
                    confirmPasswordError = confirmError,
                )
            }
            return
        }

        viewModelScope.launch {
            _createAccountState.update { it.copy(isSubmitting = true, backendNotConnected = false) }
            val passwordChars = current.password.toCharArray()
            val result = authRepository.createAccount(
                displayName = current.displayName.trim(),
                identifier = current.identifier.trim(),
                password = passwordChars,
            )
            _createAccountState.update {
                it.copy(
                    isSubmitting = false,
                    backendNotConnected = result is BackendResult.NotConfigured,
                )
            }
        }
    }

    private fun validateIdentifier(raw: String): ValidationError? {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return ValidationError.REQUIRED
        val isEmail = Patterns.EMAIL_ADDRESS.matcher(trimmed).matches()
        val digitsOnly = trimmed.filter { it.isDigit() }
        val isPhone = digitsOnly.length in 7..15 && trimmed.all { it.isDigit() || it == '+' || it == ' ' || it == '-' }
        return if (isEmail || isPhone) null else ValidationError.INVALID_IDENTIFIER
    }

    companion object {
        private const val MIN_PASSWORD_LENGTH = 8
    }
}
