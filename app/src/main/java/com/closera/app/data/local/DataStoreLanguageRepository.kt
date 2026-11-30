package com.closera.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.closera.app.domain.model.AppLanguage
import com.closera.app.domain.repository.LanguageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.closeraPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "closera_preferences",
)

class DataStoreLanguageRepository(
    private val context: Context,
) : LanguageRepository {

    private object Keys {
        val APP_LANGUAGE = stringPreferencesKey("app_language")
    }

    override val selectedLanguage: Flow<AppLanguage> =
        context.closeraPreferencesDataStore.data.map { prefs ->
            AppLanguage.fromCode(prefs[Keys.APP_LANGUAGE])
        }

    override suspend fun setLanguage(language: AppLanguage) {
        context.closeraPreferencesDataStore.edit { prefs ->
            prefs[Keys.APP_LANGUAGE] = language.code
        }
    }
}
