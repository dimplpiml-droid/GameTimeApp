package ru.example.gametimeapp.di

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.example.gametimeapp.comon.util.Constants
import ru.example.gametimeapp.data.repository.SettingsRepositoryImpl
import ru.example.gametimeapp.domain.repository.SettingsRepository
import ru.example.gametimeapp.domain.use_case.settings.ReadOnboardingStateUseCase
import ru.example.gametimeapp.domain.use_case.settings.SaveOnboardingStateUseCase
import ru.example.gametimeapp.presentation.onboarding.OnboardingViewModel
import ru.example.gametimeapp.presentation.splash.SplashViewModel

/**
 * Di - модуль приложения
 * Дата создания: 10.12.2026
 *
 */
val Context.dataStore by preferencesDataStore(Constants.DATA_STORE_NAME)
val appModule = module {
    singleOf(::SettingsRepositoryImpl){bind<SettingsRepository>()}

    factoryOf(::ReadOnboardingStateUseCase)
    factoryOf(::SaveOnboardingStateUseCase)

    viewModelOf(::SplashViewModel)
    viewModelOf(::OnboardingViewModel)
}