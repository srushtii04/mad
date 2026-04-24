package com.example.exp5

import android.content.Context

class PrefManager(context: Context) {

    private val sharedPref = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)

    fun saveUser(username: String) {
        sharedPref.edit()
            .putString("username", username)
            .putBoolean("isLoggedIn", true)
            .apply()
    }

    fun getUsername(): String? {
        return sharedPref.getString("username", "Guest")
    }

    fun isLoggedIn(): Boolean {
        return sharedPref.getBoolean("isLoggedIn", false)
    }

    fun logout() {
        sharedPref.edit().clear().apply()
    }
}