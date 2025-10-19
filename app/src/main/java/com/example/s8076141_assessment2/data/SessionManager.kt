package com.example.s8076141_assessment2.data

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveKeypass(keypass: String) {
        prefs.edit().putString(KEYPASS, keypass).apply()
    }

    fun getKeypass(): String? {
        return prefs.getString(KEYPASS, null)
    }

    fun clearSession() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val PREF_NAME = "app_session"
        private const val KEYPASS = "keypass"
    }
}