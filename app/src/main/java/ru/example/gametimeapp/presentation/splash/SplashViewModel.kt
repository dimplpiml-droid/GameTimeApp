package ru.example.gametimeapp.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import ru.example.gametimeapp.presentation.navigation.Route

/**
 *
 * Дата создания: 10.12.2026
 *
 */
class SplashViewModel() : ViewModel() {

    private val eventChannel = Channel<SplashEvent>()
    val events = eventChannel.receiveAsFlow()

    init {
        viewModelScope.launch {
            delay(2000L)
            eventChannel.send(SplashEvent.OnNavigate(Route.Onboarding))
        }
    }
}