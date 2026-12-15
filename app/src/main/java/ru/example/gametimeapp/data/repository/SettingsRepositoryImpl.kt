package ru.example.gametimeapp.data.repository

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.example.gametimeapp.di.dataStore
import ru.example.gametimeapp.domain.repository.SettingsRepository

/**
 * Репозиторий для управления настройками приложения
 * Дата создания: 11.12.2026
 * @param context контекст
 */
class SettingsRepositoryImpl(
    private val context: Context
) : SettingsRepository{

    /**
     * Функция для сохранения состояние экранов приветствия
     * @param completed просмотрены ли экраны
     */
    override suspend fun saveOnboardingState(completed: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[ONBOARDING_COMPLETED] = completed
        }
    }

    /**
     * Функция для чтения состояние экранов приветствия
     */
    override fun readOnboardingState(): Flow<Boolean> {
       return context.dataStore.data.map { preferences ->
           preferences[ONBOARDING_COMPLETED] ?: false
       }
    }

    /**
     * Объект для хранение ключей настроек DataStore
     */
    companion object{
        private val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    }
}