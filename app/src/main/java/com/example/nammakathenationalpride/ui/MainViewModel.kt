package com.example.nammakathenationalpride.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.nammakathenationalpride.data.PreferenceManager
import com.example.nammakathenationalpride.model.Hero
import com.example.nammakathenationalpride.repository.HeroRepository

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = HeroRepository(application)
    private val prefs = PreferenceManager(application)

    var currentLanguage by mutableStateOf(prefs.getLanguage())
        private set

    fun toggleLanguage() {
        currentLanguage = if (currentLanguage == "en") "kn" else "en"
        prefs.setLanguage(currentLanguage)
    }

    fun getDistricts() = repository.getDistricts()

    fun getHeroesByDistrict(district: String) = repository.getHeroesByDistrict(district)

    fun getHero(heroId: String) = repository.getHeroById(heroId)

    fun getBadges() = prefs.getBadges()

    fun addBadge(heroId: String) {
        prefs.addBadge(heroId)
    }
}