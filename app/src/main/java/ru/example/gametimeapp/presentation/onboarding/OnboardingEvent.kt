package ru.example.gametimeapp.presentation.onboarding

/**
 *
 * Дата создания: 11.12.2026
 *
 */
sealed interface OnboardingEvent {
    data object OnSaveOnboardingState: OnboardingEvent
}