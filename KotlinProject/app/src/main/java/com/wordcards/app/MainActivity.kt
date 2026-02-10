package com.wordcards.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.wordcards.app.presentation.navigation.Routes
import com.wordcards.app.presentation.navigation.WordCardsNavGraph
import com.wordcards.app.presentation.navigation.WordCardsBottomBar
import com.wordcards.app.presentation.theme.ThemeViewModel
import com.wordcards.app.presentation.theme.WordCardsTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.lifecycle.viewmodel.compose.viewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = viewModel()
            val darkTheme by themeViewModel.darkTheme.collectAsState(initial = themeViewModel.darkTheme.value)
            WordCardsTheme(darkTheme = darkTheme) {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                val showBottomBar = currentRoute in listOf(Routes.WORDS, Routes.ADD_WORD, Routes.PROFILE)
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            WordCardsBottomBar(
                                currentRoute = currentRoute ?: Routes.WORDS,
                                onNavigate = { route -> navController.navigate(route) { popUpTo(Routes.WORDS) { saveState = true }; launchSingleTop = true; restoreState = true } }
                            )
                        }
                    }
                ) {
                    WordCardsNavGraph(
                        navController = navController,
                        startDestination = Routes.WORDS,
                        onThemeChange = themeViewModel::setDarkTheme
                    )
                }
            }
        }
    }
}
