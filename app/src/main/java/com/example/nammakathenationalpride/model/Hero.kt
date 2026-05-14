package com.example.nammakathenationalpride.model

data class Hero(
    val id: String,
    val district: String,
    val name: LocalizedText,
    val description: LocalizedText,
    val story: List<StoryPage>,
    val quiz: List<QuizQuestion>,
    val latitude: Double,
    val longitude: Double
)

data class LocalizedText(
    val en: String,
    val kn: String
)

data class StoryPage(
    val image: String,
    val text: LocalizedText
)

data class QuizQuestion(
    val question: LocalizedText,
    val options: LocalizedOptions,
    val answerIndex: Int
)

data class LocalizedOptions(
    val en: List<String>,
    val kn: List<String>
)