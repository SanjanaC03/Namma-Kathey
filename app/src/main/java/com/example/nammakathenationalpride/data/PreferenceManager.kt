package com.example.nammakathenationalpride.data

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("namma_kathey_prefs", Context.MODE_PRIVATE)

    fun setLanguage(lang: String) {
        prefs.edit().putString("language", lang).apply()
    }

    fun getLanguage(): String {
        return prefs.getString("language", "en") ?: "en"
    }

    fun addBadge(heroId: String) {
        val badges = getBadges().toMutableSet()
        badges.add(heroId)
        prefs.edit().putStringSet("badges", badges).apply()
    }

    fun getBadges(): Set<String> {
        return prefs.getStringSet("badges", emptySet()) ?: emptySet()
    }
}