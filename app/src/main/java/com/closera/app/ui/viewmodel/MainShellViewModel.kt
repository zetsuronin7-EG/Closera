package com.closera.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.closera.app.domain.model.AuthSessionState
import com.closera.app.domain.model.BackendCapability
import com.closera.app.domain.model.BackendResult
import com.closera.app.domain.model.ContactSummary
import com.closera.app.domain.model.ConversationSummary
import com.closera.app.domain.model.UserProfile
import com.closera.app.domain.repository.AuthRepository
import com.closera.app.domain.repository.ContactRepository
import com.closera.app.domain.repository.ConversationRepository
import com.closera.app.domain.repository.UserProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

enum class ConversationFilter {
    ALL,
    UNREAD,
    GROUPS,
}

data class MainShellUiState(
    val sessionState: AuthSessionState = AuthSessionState.Unauthenticated,
    val conversationsResult: BackendResult<List<ConversationSummary>> =
        BackendResult.NotConfigured(BackendCapability.MESSAGING),
    val contactsResult: BackendResult<List<ContactSummary>> =
        BackendResult.NotConfigured(BackendCapability.CONTACTS),
    val profileResult: BackendResult<UserProfile?> =
        BackendResult.NotConfigured(BackendCapability.PROFILE),
    val conversationQuery: String = "",
    val conversationFilter: ConversationFilter = ConversationFilter.ALL,
    val contactQuery: String = "",
)

class MainShellViewModel(
    authRepository: AuthRepository,
    conversationRepository: ConversationRepository,
    contactRepository: ContactRepository,
    userProfileRepository: UserProfileRepository,
) : ViewModel() {

    private val conversationQuery = MutableStateFlow("")
    private val conversationFilter = MutableStateFlow(ConversationFilter.ALL)
    private val contactQuery = MutableStateFlow("")

    val uiState: StateFlow<MainShellUiState> = combine(
        authRepository.sessionState,
        conversationRepository.observeConversations(),
        contactRepository.observeContacts(),
        userProfileRepository.observeCurrentUser(),
        combine(conversationQuery, conversationFilter, contactQuery) { q, filter, cQuery ->
            Triple(q, filter, cQuery)
        },
    ) { session, conversations, contacts, profile, filters ->
        MainShellUiState(
            sessionState = session,
            conversationsResult = conversations,
            contactsResult = contacts,
            profileResult = profile,
            conversationQuery = filters.first,
            conversationFilter = filters.second,
            contactQuery = filters.third,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MainShellUiState(),
    )

    fun onConversationQueryChange(query: String) {
        conversationQuery.value = query
    }

    fun onConversationFilterChange(filter: ConversationFilter) {
        conversationFilter.value = filter
    }

    fun onContactQueryChange(query: String) {
        contactQuery.value = query
    }
}
