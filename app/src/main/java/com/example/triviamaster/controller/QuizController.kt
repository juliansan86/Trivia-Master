package com.example.triviamaster.controller

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import com.example.triviamaster.model.Difficulty
import com.example.triviamaster.model.Question
import com.example.triviamaster.model.QuestionRepository
import com.example.triviamaster.model.QuizResult
import kotlinx.coroutines.*

/**
 * [MVC - CONTROLLER]
 * Controller managing the logic and state of the quiz.
 */
class QuizController {
    private val _questions = mutableStateOf<List<Question>>(emptyList())
    
    private val _currentQuestionIndex = mutableIntStateOf(0)
    val currentQuestionIndex: State<Int> = _currentQuestionIndex

    private val _score = mutableIntStateOf(0)
    val score: State<Int> = _score

    private val _timeLeft = mutableIntStateOf(15)
    val timeLeft: State<Int> = _timeLeft

    private val _isAnswered = mutableStateOf(false)
    val isAnswered: State<Boolean> = _isAnswered

    private val _selectedIndex = mutableIntStateOf(-1)
    val selectedIndex: State<Int> = _selectedIndex

    private var timerJob: Job? = null
    private val controllerScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    val currentQuestion: Question?
        get() = if (_questions.value.isNotEmpty() && _currentQuestionIndex.intValue < _questions.value.size) {
            _questions.value[_currentQuestionIndex.intValue]
        } else null

    val totalQuestions: Int
        get() = _questions.value.size

    val isFinished: Boolean
        get() = _currentQuestionIndex.intValue >= _questions.value.size && _questions.value.isNotEmpty()

    // [MVC - CONTROLLER] Remaining questions in current category (exposed to view)
    fun getRemainingCount(category: String): Int = QuestionRepository.getRemainingCount(category)

    fun loadQuestions(category: String, difficulty: Difficulty? = null) {
        resetQuizState()
        _questions.value = if (category == "Aleatorio") {
            QuestionRepository.getRandomQuestions(amount = 10, difficulty = difficulty)
        } else {
            QuestionRepository.getQuestionsByCategory(category, amount = 10, difficulty = difficulty)
        }
        startTimer()
    }

    fun checkAnswer(index: Int): Boolean {
        if (_isAnswered.value) return false
        
        _isAnswered.value = true
        _selectedIndex.intValue = index
        timerJob?.cancel()

        val correct = currentQuestion?.correctAnswerIndex == index
        if (correct) {
            _score.intValue++
        }
        return correct
    }

    fun nextQuestion() {
        _currentQuestionIndex.intValue++
        _isAnswered.value = false
        _selectedIndex.intValue = -1
        _timeLeft.intValue = 15
        if (!isFinished) {
            startTimer()
        }
    }

    // Full reset including anti-repetition record
    fun resetQuiz() {
        QuestionRepository.resetShownQuestions()
        resetQuizState()
    }

    private fun resetQuizState() {
        _currentQuestionIndex.intValue = 0
        _score.intValue = 0
        _isAnswered.value = false
        _selectedIndex.intValue = -1
        _timeLeft.intValue = 15
        _questions.value = emptyList()
        timerJob?.cancel()
    }

    fun getResult(): QuizResult {
        val total = _questions.value.size
        val correct = _score.intValue
        val incorrect = total - correct
        val percentage = if (total > 0) (correct.toFloat() / total.toFloat()) * 100 else 0f
        return QuizResult(total, correct, incorrect, percentage)
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = controllerScope.launch {
            while (_timeLeft.intValue > 0) {
                delay(1000)
                _timeLeft.intValue--
            }
            if (!_isAnswered.value) {
                checkAnswer(-1) // Time out
            }
        }
    }
    
    fun onCleared() {
        controllerScope.cancel()
    }
}
