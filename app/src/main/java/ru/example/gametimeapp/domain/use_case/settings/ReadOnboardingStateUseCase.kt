package ru.example.gametimeapp.domain.use_case.settings

import kotlinx.coroutines.flow.Flow
import ru.example.gametimeapp.domain.repository.SettingsRepository

/**
 *
 * Дата создания: 11.12.2026
 * UseCase для чтения состояния прохождения приветственных экранов
 */
class ReadOnboardingStateUseCase(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(): Flow<Boolean>{
        return settingsRepository.readOnboardingState()
    }
}