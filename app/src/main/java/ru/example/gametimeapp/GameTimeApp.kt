package ru.example.gametimeapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import ru.example.gametimeapp.di.appModule

/**
 * Главный класс приложения. Запускается самым первым и запускает koin
 * Дата создания: 10.12.2026
 *
 */

class GameTimeApp: Application(){
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@GameTimeApp)
            modules(appModule)
        }
    }
}