package com.closera.app.data.remote.stub

import com.closera.app.domain.model.AuthSessionState
import com.closera.app.domain.model.BackendCapability
import com.closera.app.domain.model.BackendResult
import com.closera.app.domain.model.ContactSummary
import com.closera.app.domain.model.ConversationSummary
import com.closera.app.domain.model.UserProfile
import com.closera.app.domain.repository.AuthRepository
import com.closera.app.domain.repository.CallCapabilityRepository
import com.closera.app.domain.repository.ContactRepository
import com.closera.app.domain.repository.ConversationRepository
import com.closera.app.domain.repository.UserProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf

// TODO(BACKEND): Replace stub repositories with Firebase Auth, Firestore, Storage, and FCM
//  implementations once backend provisioning and server-side security rules are configured.

class StubAuthRepository : AuthRepository {
    private val _sessionState = MutableStateFlow<AuthSessionState>(AuthSessionState.Unauthenticated)
    override val sessionState: Flow<AuthSessionState> = _sessionState

    override suspend fun signIn(identifier: String, password: CharArray): BackendResult<Unit> {
        // Security hygiene: zero out sensitive character buffer immediately; never store plaintext.
        password.fill('\u0000')
        // TODO(BACKEND): Connect Firebase Authentication / verified auth endpoint.
        return BackendResult.NotConfigured(BackendCapability.AUTHENTICATION)
    }

    override suspend fun createAccount(
        displayName: String,
        identifier: String,
        password: CharArray,
    ): BackendResult<Unit> {
        password.fill('\u0000')
        // TODO(BACKEND): Connect Firebase Authentication account creation and profile provisioning.
        return BackendResult.NotConfigured(BackendCapability.AUTHENTICATION)
    }

    override suspend fun signOut(): BackendResult<Unit> {
        // TODO(BACKEND): Revoke session tokens and sign out from auth provider.
        return BackendResult.NotConfigured(BackendCapability.AUTHENTICATION)
    }
}

class StubConversationRepository : ConversationRepository {
    override fun observeConversations(): Flow<BackendResult<List<ConversationSummary>>> =
        // TODO(BACKEND): Stream user-authorized conversations from Firestore with offline caching.
        flowOf(BackendResult.NotConfigured(BackendCapability.MESSAGING))
}

class StubContactRepository : ContactRepository {
    override fun observeContacts(): Flow<BackendResult<List<ContactSummary>>> =
        // TODO(BACKEND): Fetch verified contacts under strict per-user authorization rules.
        flowOf(BackendResult.NotConfigured(BackendCapability.CONTACTS))
}

class StubUserProfileRepository : UserProfileRepository {
    override fun observeCurrentUser(): Flow<BackendResult<UserProfile?>> =
        // TODO(BACKEND): Observe authenticated user's profile document in Firestore.
        flowOf(BackendResult.NotConfigured(BackendCapability.PROFILE))

    override suspend fun updateDisplayName(displayName: String): BackendResult<Unit> {
        // TODO(BACKEND): Persist profile updates after authentication and authorization checks.
        return BackendResult.NotConfigured(BackendCapability.PROFILE)
    }
}

class StubCallCapabilityRepository : CallCapabilityRepository {
    override fun isCallingAvailableInRegion(countryCode: String): Boolean {
        // TODO(BACKEND): Evaluate regional VoIP legal availability and WebRTC backend readiness.
        return false
    }
}
