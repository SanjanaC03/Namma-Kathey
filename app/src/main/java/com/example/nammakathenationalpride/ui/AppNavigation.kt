package com.example.nammakathenationalpride.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nammakathenationalpride.ui.screens.*

@Composable
fun AppNavigation(viewModel: MainViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "districts") {
        composable("districts") {
            DistrictListScreen(viewModel, onDistrictClick = { district ->
                navController.navigate("heroes/$district")
            }, onProfileClick = {
                navController.navigate("profile")
            })
        }
        composable(
            "heroes/{district}",
            arguments = listOf(navArgument("district") { type = NavType.StringType })
        ) { backStackEntry ->
            val district = backStackEntry.arguments?.getString("district") ?: ""
            HeroListScreen(viewModel, district, onHeroClick = { heroId ->
                navController.navigate("story/$heroId")
            }, onBack = { navController.popBackStack() })
        }
        composable(
            "story/{heroId}",
            arguments = listOf(navArgument("heroId") { type = NavType.StringType })
        ) { backStackEntry ->
            val heroId = backStackEntry.arguments?.getString("heroId") ?: ""
            StoryScreen(viewModel, heroId, onStartQuiz = {
                navController.navigate("quiz/$heroId")
            }, onBack = { navController.popBackStack() })
        }
        composable(
            "quiz/{heroId}",
            arguments = listOf(navArgument("heroId") { type = NavType.StringType })
        ) { backStackEntry ->
            val heroId = backStackEntry.arguments?.getString("heroId") ?: ""
            QuizScreen(viewModel, heroId, onQuizComplete = {
                navController.navigate("profile") {
                    popUpTo("districts")
                }
            }, onBack = { navController.popBackStack() })
        }
        composable("profile") {
            ProfileScreen(viewModel, onBack = { navController.popBackStack() })
        }
    }
}