package com.closera.app.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.closera.app.data.local.DataStoreLanguageRepository
import com.closera.app.data.remote.stub.StubAuthRepository
import com.closera.app.data.remote.stub.StubCallCapabilityRepository
import com.closera.app.data.remote.stub.StubContactRepository
import com.closera.app.data.remote.stub.StubConversationRepository
import com.closera.app.data.remote.stub.StubUserProfileRepository
import com.closera.app.domain.repository.AuthRepository
import com.closera.app.domain.repository.CallCapabilityRepository
import com.closera.app.domain.repository.ContactRepository
import com.closera.app.domain.repository.ConversationRepository
import com.closera.app.domain.repository.LanguageRepository
import com.closera.app.domain.repository.UserProfileRepository

interface AppContainer {
    val languageRepository: LanguageRepository
    val authRepository: AuthRepository
    val conversationRepository: ConversationRepository
    val contactRepository: ContactRepository
    val userProfileRepository: UserProfileRepository
    val callCapabilityRepository: CallCapabilityRepository
}

class CloseraAppContainer(context: Context) : AppContainer {
    private val appContext = context.applicationContext

    override val languageRepository: LanguageRepository by lazy {
        DataStoreLanguageRepository(appContext)
    }

    override val authRepository: AuthRepository by lazy {
        StubAuthRepository()
    }

    override val conversationRepository: ConversationRepository by lazy {
        StubConversationRepository()
    }

    override val contactRepository: ContactRepository by lazy {
        StubContactRepository()
    }

    override val userProfileRepository: UserProfileRepository by lazy {
        StubUserProfileRepository()
    }

    override val callCapabilityRepository: CallCapabilityRepository by lazy {
        StubCallCapabilityRepository()
    }
}

class CloseraViewModelFactory<VM : ViewModel>(
    private val creator: () -> VM,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = creator() as T
}
