package ru.example.gametimeapp.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import ru.example.gametimeapp.domain.use_case.settings.ReadOnboardingStateUseCase
import ru.example.gametimeapp.presentation.navigation.Route

/**
 * ViewModel экрана Splash
 *  проверяет прошел ли пользователь Onboarding,
 *  и определяет, на какой экран его направить
 * Дата создания: 10.12.2026
 *
 */
class SplashViewModel(
    private val readOnboardingStateUseCase: ReadOnboardingStateUseCase
) : ViewModel() {

    private val eventChannel = Channel<SplashEvent>()
    val events = eventChannel.receiveAsFlow()

    init {
        viewModelScope.launch {
            delay(2000L)
            readOnboardingStateUseCase().collect { completed ->
//                if (completed) {
//                    eventChannel.send(SplashEvent.OnNavigate(Route.Landing))
//                }
//                else{
//                    eventChannel.send(SplashEvent.OnNavigate(Route.Onboarding))
//                }
                eventChannel.send(SplashEvent.OnNavigate(Route.Onboarding))
            }
        }
    }
}