package ru.example.gametimeapp.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import ru.example.gametimeapp.domain.use_case.settings.SaveOnboardingStateUseCase

/**
 *
 * Дата создания: 11.12.2026
 *
 */
class OnboardingViewModel(
    private val saveOnboardingStateUseCase: SaveOnboardingStateUseCase
) : ViewModel() {

    private val eventsChannel = Channel<OnboardingEvent>()
    val events = eventsChannel.receiveAsFlow()

    fun onEvent(event: OnboardingEvent) {
        when (event) {
            OnboardingEvent.OnSaveOnboardingState -> {
                viewModelScope.launch {
                    saveOnboardingStateUseCase(true)
                    eventsChannel.send(OnboardingEvent.OnSaveOnboardingState)
                }
            }
        }
    }
}