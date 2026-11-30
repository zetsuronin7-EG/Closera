package com.closera.app.domain.repository

import com.closera.app.domain.model.AppLanguage
import com.closera.app.domain.model.AuthSessionState
import com.closera.app.domain.model.BackendResult
import com.closera.app.domain.model.ContactSummary
import com.closera.app.domain.model.ConversationSummary
import com.closera.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface LanguageRepository {
    val selectedLanguage: Flow<AppLanguage>
    suspend fun setLanguage(language: AppLanguage)
}

interface AuthRepository {
    val sessionState: Flow<AuthSessionState>

    /**
     * Authenticates a user against a verified backend identity provider.
     * Password buffers must be cleared by the caller/implementation immediately after transmission.
     */
    suspend fun signIn(identifier: String, password: CharArray): BackendResult<Unit>

    suspend fun createAccount(
        displayName: String,
        identifier: String,
        password: CharArray,
    ): BackendResult<Unit>

    suspend fun signOut(): BackendResult<Unit>
}

interface ConversationRepository {
    fun observeConversations(): Flow<BackendResult<List<ConversationSummary>>>
}

interface ContactRepository {
    fun observeContacts(): Flow<BackendResult<List<ContactSummary>>>
}

interface UserProfileRepository {
    fun observeCurrentUser(): Flow<BackendResult<UserProfile?>>
    suspend fun updateDisplayName(displayName: String): BackendResult<Unit>
}

interface CallCapabilityRepository {
    /**
     * Evaluates whether VoIP/video calling is legally permitted and technically enabled
     * for the given ISO country code.
     */
    fun isCallingAvailableInRegion(countryCode: String): Boolean
}
