package com.wordcards.app.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.wordcards.app.presentation.addword.AddWordScreen
import com.wordcards.app.presentation.auth.LoginScreen
import com.wordcards.app.presentation.auth.RegisterScreen
import com.wordcards.app.presentation.profile.ProfileScreen
import com.wordcards.app.presentation.words.WordsScreen

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val WORDS = "words"
    const val ADD_WORD = "add_word"
    const val PROFILE = "profile"
}

@Composable
fun WordCardsNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.WORDS,
    onThemeChange: (Boolean) -> Unit
) {
    val animSpec = tween<Float>(300)

    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = { fadeIn(animSpec) },
        exitTransition = { fadeOut(animSpec) }
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.WORDS) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(Routes.REGISTER) }
            )
        }
        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Routes.WORDS) {
                        popUpTo(Routes.REGISTER) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.navigateUp() }
            )
        }
        composable(Routes.WORDS) {
            WordsScreen()
        }
        composable(Routes.ADD_WORD) {
            AddWordScreen()
        }
        composable(Routes.PROFILE) {
            ProfileScreen(
                onThemeChange = onThemeChange,
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onLoginClick = { navController.navigate(Routes.LOGIN) }
            )
        }
    }
}
