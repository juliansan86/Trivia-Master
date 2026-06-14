package com.example.triviamaster.view

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.triviamaster.controller.QuizController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(controller: QuizController, onQuizFinished: () -> Unit) {
    val currentQuestion = controller.currentQuestion
    val isAnswered = controller.isAnswered.value
    val selectedIndex = controller.selectedIndex.value
    val timeLeft = controller.timeLeft.value
    val currentQuestionIndex = controller.currentQuestionIndex.value
    
    // Disable back button during quiz
    BackHandler(enabled = true) {
        // Do nothing
    }

    if (controller.isFinished) {
        onQuizFinished()
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Trivia Master") },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        Icon(Icons.Default.Timer, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = timeLeft.toString(),
                            fontWeight = FontWeight.Bold,
                            color = if (timeLeft <= 5) Color.Red else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val total = if (controller.totalQuestions > 0) controller.totalQuestions else 1
            LinearProgressIndicator(
                progress = { (currentQuestionIndex + 1).toFloat() / total.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
            )

            Spacer(modifier = Modifier.height(24.dp))

            currentQuestion?.let { question ->
                Text(
                    text = question.questionText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    question.options.forEachIndexed { index, option ->
                        val isCorrect = index == question.correctAnswerIndex
                        val isSelected = index == selectedIndex
                        
                        val containerColor = when {
                            isAnswered && isCorrect -> Color(0xFF4CAF50) // Green
                            isAnswered && isSelected && !isCorrect -> Color(0xFFF44336) // Red
                            isSelected -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        
                        val contentColor = when {
                            isAnswered && (isCorrect || (isSelected && !isCorrect)) -> Color.White
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }

                        Button(
                            onClick = { controller.checkAnswer(index) },
                            enabled = !isAnswered,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = containerColor,
                                contentColor = contentColor,
                                disabledContainerColor = containerColor,
                                disabledContentColor = contentColor
                            ),
                            shape = MaterialTheme.shapes.medium,
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            Text(
                                text = option,
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                if (isAnswered) {
                    Button(
                        onClick = { controller.nextQuestion() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        Text("Siguiente", fontSize = 18.sp)
                    }
                }
            }
        }
    }
}
