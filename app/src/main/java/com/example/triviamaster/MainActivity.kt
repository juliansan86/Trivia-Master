package com.example.triviamaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.triviamaster.controller.QuizController
import com.example.triviamaster.navigation.AppNavigation
import com.example.triviamaster.ui.theme.TriviaMasterTheme

/**
 * Entry point of the application.
 * Role in MVC: Activity/Host.
 */
class MainActivity : ComponentActivity() {
    
    // Inyectado manualmente como se solicita (instancia persistente durante la vida de la Activity)
    private val quizController = QuizController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TriviaMasterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // El Controller se pasa a la capa de Navegación/Vista
                    AppNavigation(controller = quizController)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        quizController.onCleared()
    }
}
