package ru.example.gametimeapp.presentation.create_account

/**
 *
 * Дата создания: 15.12.2026
 * все возможные события на экране CreateAccount
 */
sealed interface LoginEvents {
    data object OnCreateAccountClick: LoginEvents
    data object OnLoginClick: LoginEvents
    data object OnTogglePasswordVisibility: LoginEvents
    data object OnToggleConfirmPasswordVisibility: LoginEvents
}