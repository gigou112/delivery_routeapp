package com.example.triviaapp

data class TriviaQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: String,
    val category: Category,
    val difficulty: Difficulty
)

enum class Category(val label: String) {
    ALLEMAAL("Alle categorieën"),
    AARDRIJKSKUNDE("Aardrijkskunde"),
    WETENSCHAP("Wetenschap"),
    GESCHIEDENIS("Geschiedenis")
}

enum class Difficulty(val label: String) {
    ALLEMAAL("Alle niveaus"),
    MAKKELIJK("Makkelijk"),
    GEMIDDELD("Gemiddeld"),
    MOEILIJK("Moeilijk")
}
