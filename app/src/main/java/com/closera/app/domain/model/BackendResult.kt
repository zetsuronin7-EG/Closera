package com.closera.app.domain.model

sealed interface BackendResult<out T> {
    data class Success<T>(val data: T) : BackendResult<T>
    data class NotConfigured(val capability: BackendCapability) : BackendResult<Nothing>
    data class Error(val reason: String? = null) : BackendResult<Nothing>
}

enum class BackendCapability {
    AUTHENTICATION,
    MESSAGING,
    CONTACTS,
    PROFILE,
    MEDIA_STORAGE,
    PUSH_NOTIFICATIONS,
    CALLING,
}
