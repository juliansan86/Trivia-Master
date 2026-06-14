package com.example.triviamaster.model

/**
 * Model representing the results of a quiz session.
 * Role in MVC: Data object (Model).
 */
data class QuizResult(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val incorrectAnswers: Int,
    val percentage: Float
)
