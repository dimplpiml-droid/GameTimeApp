package ru.example.gametimeapp.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ru.example.gametimeapp.presentation.landing.LandingRoot
import ru.example.gametimeapp.presentation.onboarding.OnboardingRoot
import ru.example.gametimeapp.presentation.splash.SplashRoot

/**
 * основной граф наваигации
 * Дата создания: 10.12.2026
 *
 */
@Composable
fun NavigationRoot() {
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()

    NavHost(
        modifier = Modifier.fillMaxSize(),
        navController = navController,
        startDestination = Route.Splash
    ) {
        composable<Route.Splash> {
            SplashRoot(
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(Route.Splash) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable<Route.Onboarding> {
            OnboardingRoot(
                onSaveOnboardingState = {
                    navController.navigate(Route.CreateAccount) {
                        popUpTo(Route.Onboarding){
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable<Route.Landing> {
            LandingRoot()
        }
    }
}