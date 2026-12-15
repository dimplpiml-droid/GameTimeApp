package ru.example.gametimeapp.domain.use_case.settings

import ru.example.gametimeapp.domain.repository.SettingsRepository

/**
 *
 * Дата создания: 11.12.2026
 * UseCase для сохранения состояния прохождения приветственных экранов
 */
class SaveOnboardingStateUseCase(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(completed: Boolean){
        settingsRepository.saveOnboardingState(completed)
    }
}