package com.closera.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.closera.app.domain.model.AppLanguage
import com.closera.app.domain.repository.LanguageRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LanguageViewModel(
    private val languageRepository: LanguageRepository,
) : ViewModel() {

    val selectedLanguage: StateFlow<AppLanguage> =
        languageRepository.selectedLanguage.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = AppLanguage.DEFAULT,
        )

    fun selectLanguage(language: AppLanguage) {
        viewModelScope.launch {
            languageRepository.setLanguage(language)
        }
    }
}
