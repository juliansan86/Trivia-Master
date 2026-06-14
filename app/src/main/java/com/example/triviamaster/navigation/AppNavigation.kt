package com.example.triviamaster.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.triviamaster.controller.QuizController
import com.example.triviamaster.view.HomeScreen
import com.example.triviamaster.view.QuizScreen
import com.example.triviamaster.view.ResultScreen

sealed class AppRoutes(val route: String) {
    object Home : AppRoutes("home")
    object Quiz : AppRoutes("quiz/{category}") {
        fun createRoute(category: String) = "quiz/$category"
    }
    object Results : AppRoutes("results")
}

/**
 * Main navigation component.
 * Role in MVC: Coordinator.
 */
@Composable
fun AppNavigation(controller: QuizController) {
    val navController = rememberNavController()

    NavHost(
        navController = navController, 
        startDestination = AppRoutes.Home.route,
        enterTransition = { slideInHorizontally { it } + fadeIn() },
        exitTransition = { slideOutHorizontally { -it } + fadeOut() },
        popEnterTransition = { slideInHorizontally { -it } + fadeIn() },
        popExitTransition = { slideOutHorizontally { it } + fadeOut() }
    ) {
        composable(AppRoutes.Home.route) {
            HomeScreen(
                controller = controller,
                onCategorySelected = { category, difficulty ->
                    controller.loadQuestions(category, difficulty)
                    navController.navigate(AppRoutes.Quiz.createRoute(category))
                }
            )
        }

        composable(
            route = AppRoutes.Quiz.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) {
            QuizScreen(
                controller = controller,
                onQuizFinished = {
                    navController.navigate(AppRoutes.Results.route) {
                        popUpTo(AppRoutes.Home.route)
                    }
                }
            )
        }

        composable(AppRoutes.Results.route) {
            ResultScreen(
                result = controller.getResult(),
                onRestart = {
                    controller.resetQuiz() // Full reset on restart
                    navController.navigate(AppRoutes.Home.route) {
                        popUpTo(AppRoutes.Home.route) { inclusive = true }
                    }
                },
                onHome = {
                    // Home usually doesn't reset anti-repetition unless specified, 
                    // but we call resetQuiz() to be safe if desired
                    navController.navigate(AppRoutes.Home.route) {
                        popUpTo(AppRoutes.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
