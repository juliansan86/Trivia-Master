package com.example.triviamaster.model

/**
 * [MVC - MODEL]
 * Enum for question difficulty.
 */
enum class Difficulty { EASY, MEDIUM, HARD }

/**
 * [MVC - MODEL]
 * Model representing a single trivia question.
 */
data class Question(
    val id: Int,
    val category: String,
    val difficulty: Difficulty,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)
