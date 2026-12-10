package ru.example.gametimeapp.di

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.example.gametimeapp.comon.util.Constants
import ru.example.gametimeapp.presentation.splash.SplashViewModel

/**
 * Di - модуль приложения
 * Дата создания: 10.12.2026
 *
 */
val Context.dataStore by preferencesDataStore(Constants.DATA_STORE_NAME)
val appModule = module {

    viewModelOf(::SplashViewModel)
}