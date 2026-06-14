package com.example.triviamaster.view

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.triviamaster.model.QuizResult

@Composable
fun ResultScreen(
    result: QuizResult,
    onRestart: () -> Unit,
    onHome: () -> Unit
) {
    val animatedProgress = remember { Animatable(0f) }

    LaunchedEffect(result.percentage) {
        animatedProgress.animateTo(
            targetValue = result.percentage / 100f,
            animationSpec = tween(durationMillis = 1000)
        )
    }

    val message = when {
        result.percentage >= 90f -> "¡Excelente!"
        result.percentage >= 60f -> "¡Buen trabajo!"
        else -> "¡Sigue practicando!"
    }

    val color = when {
        result.percentage >= 90f -> Color(0xFF4CAF50)
        result.percentage >= 60f -> Color(0xFF2196F3)
        else -> Color(0xFFF44336)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Resultado",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { animatedProgress.value },
                modifier = Modifier.size(200.dp),
                strokeWidth = 12.dp,
                color = color,
                trackColor = color.copy(alpha = 0.1f)
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "${(animatedProgress.value * 100).toInt()}%",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = color
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = message,
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium,
            color = color
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total de preguntas:", fontSize = 16.sp)
                    Text("${result.totalQuestions}", fontWeight = FontWeight.Bold)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Correctas:", fontSize = 16.sp)
                    Text("${result.correctAnswers}", color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Incorrectas:", fontSize = 16.sp)
                    Text("${result.incorrectAnswers}", color = Color(0xFFF44336), fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onRestart,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Jugar de nuevo")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onHome,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Home, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Volver al inicio")
        }
    }
}
