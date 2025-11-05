package com.example.technologystore.Helper

import android.content.Context

class SessionManager(context: Context) {

    private val tinyDB = TinyDB(context)

    companion object {
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_INTRO_SEEN = "intro_seen"
    }

    fun isLoggedIn(): Boolean {
        return tinyDB.getBoolean(KEY_IS_LOGGED_IN)
    }

    fun setLoggedIn(isLoggedIn: Boolean) {
        tinyDB.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)
    }

    fun logout() {
        tinyDB.putBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun isIntroSeen(): Boolean {
        return tinyDB.getBoolean(KEY_INTRO_SEEN)
    }

    fun setIntroSeen() {
        tinyDB.putBoolean(KEY_INTRO_SEEN, true)
    }

    fun clearAll() {
        tinyDB.clear()
    }
}
