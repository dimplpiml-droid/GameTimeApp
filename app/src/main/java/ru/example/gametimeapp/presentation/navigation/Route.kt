package ru.example.gametimeapp.presentation.navigation

import kotlinx.serialization.Serializable

/**
 * Классы навигации
 * Дата создания: 10.12.2026
 *
 */
sealed interface Route {

    @Serializable
    data object Splash: Route

    @Serializable
    data object Onboarding: Route
    @Serializable
    data object Landing: Route
    @Serializable
    data object CreateAccount
}