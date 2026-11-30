package com.closera.app.domain.model

data class UserProfile(
    val id: String,
    val displayName: String,
    val handle: String,
    val statusMessage: String,
)

sealed interface AuthSessionState {
    data object Loading : AuthSessionState
    data object Unauthenticated : AuthSessionState
    data class Authenticated(val user: UserProfile) : AuthSessionState
}

enum class EncryptionStatus {
    NOT_ACTIVE,
    PROTOCOL_VERIFIED,
}

data class ConversationSummary(
    val id: String,
    val title: String,
    val lastMessagePreview: String?,
    val unreadCount: Int,
    val isGroup: Boolean,
    val encryptionStatus: EncryptionStatus,
)

data class ContactSummary(
    val id: String,
    val displayName: String,
    val handle: String,
    val isVerified: Boolean,
)
