package ru.example.gametimeapp.presentation.splash

import ru.example.gametimeapp.presentation.navigation.Route

/**
 * События которые могут происходить на экране Splash
 * Дата создания: 10.12.2026
 *
 */
sealed interface SplashEvent {
    //прееход на указанный экран
    data class OnNavigate(val route: Route): SplashEvent
}