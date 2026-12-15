package ru.example.gametimeapp.domain.repository

import kotlinx.coroutines.flow.Flow

/**
 * интерфейс для работы с настройками приложения
 * Дата создания: 11.12.2026
 *
 */
interface SettingsRepository {
    suspend fun saveOnboardingState(completed: Boolean)
    fun readOnboardingState(): Flow<Boolean>
}