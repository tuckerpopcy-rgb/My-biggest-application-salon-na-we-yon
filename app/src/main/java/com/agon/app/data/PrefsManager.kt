package com.agon.app.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.agon.app.ui.theme.PremiumTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "salon_prefs")

/**
 * User preferences stored in DataStore.
 * Includes theme, language, haptic, click sounds, login state, etc.
 */
class PrefsManager(private val context: Context) {

    companion object {
        val KEY_THEME = stringPreferencesKey("theme")
        val KEY_DARK_MODE = stringPreferencesKey("dark_mode")
        val KEY_LANGUAGE = stringPreferencesKey("language")
        val KEY_TRIBE = stringPreferencesKey("tribe")
        val KEY_HAPTIC = booleanPreferencesKey("haptic")
        val KEY_CLICK_SOUND = booleanPreferencesKey("click_sound")
        val KEY_NOTIFICATIONS = booleanPreferencesKey("notifications")
        val KEY_TUTORIAL_SHOWN = booleanPreferencesKey("tutorial_shown")
        val KEY_LOGGED_IN_USER_ID = longPreferencesKey("logged_in_user_id")
        val KEY_PREMIUM_THEME = stringPreferencesKey("premium_theme")
        val KEY_LAST_UPDATE_CHECK = longPreferencesKey("last_update_check")
        val KEY_DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
        val KEY_FONT_SIZE = intPreferencesKey("font_size")
        val KEY_AUTO_UPDATE = booleanPreferencesKey("auto_update")
    }

    val hapticEnabled: Flow<Boolean> = context.dataStore.data.map { it[KEY_HAPTIC] ?: true }
    val clickSoundEnabled: Flow<Boolean> = context.dataStore.data.map { it[KEY_CLICK_SOUND] ?: true }
    val notificationsEnabled: Flow<Boolean> = context.dataStore.data.map { it[KEY_NOTIFICATIONS] ?: true }
    val tutorialShown: Flow<Boolean> = context.dataStore.data.map { it[KEY_TUTORIAL_SHOWN] ?: false }
    val loggedInUserId: Flow<Long> = context.dataStore.data.map { it[KEY_LOGGED_IN_USER_ID] ?: 0L }
    val theme: Flow<String> = context.dataStore.data.map { it[KEY_THEME] ?: "Salon" }
    val language: Flow<String> = context.dataStore.data.map { it[KEY_LANGUAGE] ?: "English" }
    val tribe: Flow<String> = context.dataStore.data.map { it[KEY_TRIBE] ?: "" }
    val darkMode: Flow<String> = context.dataStore.data.map { it[KEY_DARK_MODE] ?: "system" }
    val premiumTheme: Flow<String> = context.dataStore.data.map { it[KEY_PREMIUM_THEME] ?: PremiumTheme.DEFAULT.name }
    val fontSize: Flow<Int> = context.dataStore.data.map { it[KEY_FONT_SIZE] ?: 16 }
    val autoUpdate: Flow<Boolean> = context.dataStore.data.map { it[KEY_AUTO_UPDATE] ?: true }

    suspend fun setHapticEnabled(enabled: Boolean) {
        context.dataStore.edit { it[KEY_HAPTIC] = enabled }
    }

    suspend fun setClickSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { it[KEY_CLICK_SOUND] = enabled }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[KEY_NOTIFICATIONS] = enabled }
    }

    suspend fun setTutorialShown(shown: Boolean) {
        context.dataStore.edit { it[KEY_TUTORIAL_SHOWN] = shown }
    }

    suspend fun setLoggedInUserId(id: Long) {
        context.dataStore.edit { it[KEY_LOGGED_IN_USER_ID] = id }
    }

    suspend fun logout() {
        context.dataStore.edit { it.remove(KEY_LOGGED_IN_USER_ID) }
    }

    suspend fun setTheme(theme: String) {
        context.dataStore.edit { it[KEY_THEME] = theme }
    }

    suspend fun setLanguage(language: String) {
        context.dataStore.edit { it[KEY_LANGUAGE] = language }
    }

    suspend fun setTribe(tribe: String) {
        context.dataStore.edit { it[KEY_TRIBE] = tribe }
    }

    suspend fun setDarkMode(mode: String) {
        context.dataStore.edit { it[KEY_DARK_MODE] = mode }
    }

    suspend fun setPremiumTheme(theme: PremiumTheme) {
        context.dataStore.edit { it[KEY_PREMIUM_THEME] = theme.name }
    }

    suspend fun setFontSize(size: Int) {
        context.dataStore.edit { it[KEY_FONT_SIZE] = size }
    }

    suspend fun setAutoUpdate(enabled: Boolean) {
        context.dataStore.edit { it[KEY_AUTO_UPDATE] = enabled }
    }

    suspend fun setDynamicColor(enabled: Boolean) {
        context.dataStore.edit { it[KEY_DYNAMIC_COLOR] = enabled }
    }
}
