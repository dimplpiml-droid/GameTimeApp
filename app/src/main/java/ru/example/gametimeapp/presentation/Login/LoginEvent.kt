package ru.example.gametimeapp.presentation.Login

import ru.example.gametimeapp.presentation.create_account.LoginEvents

/**
 *
 * Дата создания: 15.12.2026
 *
 */
sealed interface LoginEvents {
    data object OnCreateAccountClick: LoginEvents
    data object OnLoginClick: LoginEvents
    data object OnTogglePasswordVisibility: LoginEvents
}