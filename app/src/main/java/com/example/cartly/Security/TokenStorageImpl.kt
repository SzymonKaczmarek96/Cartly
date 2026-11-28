package com.example.cartly.Security

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("secure_prefs")

class TokenStorageImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : TokenStorage {

    private val ACCESS_TOKEN = stringPreferencesKey("access_token")
    private val REFRESH_TOKEN = stringPreferencesKey("refresh_token")

    override suspend fun saveToken(token: String, refreshToken: String) {
        context.dataStore.edit {
            it[ACCESS_TOKEN] = token
            it[REFRESH_TOKEN] = refreshToken
        }
    }

    override suspend fun getAccessToken() = context.dataStore.data.first()[ACCESS_TOKEN]

    override suspend fun getRefreshToken() = context.dataStore.data.first()[REFRESH_TOKEN]
}