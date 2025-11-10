package com.route.data.dataSource.local.dataStore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.route.domain.repository.localStorage.PrefsHelper
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PrefsHelperImpl @Inject constructor(
    private val preferences: DataStore<Preferences>
) : PrefsHelper {
    companion object {
        val token_key = "token"
    }

    override suspend fun getToken(): String {
        return preferences.data.map { prefs ->
            prefs[stringPreferencesKey(token_key)]
        }.first() ?: ""
    }

    override suspend fun setToken(token: String) {
        preferences.edit { prefs ->
            prefs[stringPreferencesKey(token_key)] = token
        }
    }
}