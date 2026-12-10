package ru.example.gametimeapp.presentation.splash

import ru.example.gametimeapp.presentation.navigation.Route

/**
 *
 * Дата создания: 10.12.2026
 *
 */
sealed interface SplashEvent {
    data class OnNavigate(val route: Route): SplashEvent
}