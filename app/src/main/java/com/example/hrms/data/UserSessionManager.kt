package com.example.hrms.data

import android.content.Context

/**
 * UserSessionManager stores simple login state for app start decisions.
 */
class UserSessionManager(context: Context) {

    private val preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun isLoggedIn(): Boolean {
        return preferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun setLoggedIn(value: Boolean) {
        preferences.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()
    }

    companion object {
        private const val PREF_NAME = "doctor_app_session"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }
}

