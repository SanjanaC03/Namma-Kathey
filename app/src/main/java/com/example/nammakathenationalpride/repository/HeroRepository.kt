package com.example.nammakathenationalpride.repository

import android.content.Context
import com.example.nammakathenationalpride.model.Hero
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.InputStreamReader

class HeroRepository(private val context: Context) {
    fun getHeroes(): List<Hero> {
        val inputStream = context.assets.open("heroes.json")
        val reader = InputStreamReader(inputStream)
        val type = object : TypeToken<List<Hero>>() {}.type
        return Gson().fromJson(reader, type)
    }

    fun getHeroById(id: String): Hero? {
        return getHeroes().find { it.id == id }
    }

    fun getHeroesByDistrict(district: String): List<Hero> {
        return getHeroes().filter { it.district == district }
    }
    
    fun getDistricts(): List<String> {
        return getHeroes().map { it.district }.distinct()
    }
}