package ru.example.gametimeapp.presentation.onboarding

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import buttons.PrimaryButton
import indicator.Pagination
import org.koin.compose.viewmodel.koinViewModel
import ru.example.gametimeapp.comon.util.ObserveAsEvents
import ru.example.gametimeapp.presentation.onboarding.components.OnboardingPagerScreen
import ru.example.uikit.ui.theme.GameTimeTheme

/**
 *
 * Дата создания: 10.12.2026
 *
 */
@Composable
fun OnboardingRoot(
    onSaveOnboardingState: () -> Unit,
    viewModel: OnboardingViewModel = koinViewModel()
) {

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            OnboardingEvent.OnSaveOnboardingState -> {
                onSaveOnboardingState()
            }
        }
    }

    OnboardingScreen(
        onEvent = viewModel::onEvent
    )
}

@Composable
fun OnboardingScreen(
    onEvent: (OnboardingEvent) -> Unit
) {
    val pagerState = rememberPagerState { 3 }

    val pages = remember {
        listOf(
            OnboardingPage.First,
            OnboardingPage.Second,
            OnboardingPage.Third
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 45.dp)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { index ->
            OnboardingPagerScreen(
                page = pages[index]
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 75.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (pagerState.currentPage == 2) {
                PrimaryButton(
                    label = "Let’s Combat!",
                    onClick = {
                        onEvent(OnboardingEvent.OnSaveOnboardingState)
                    }
                )
            } else {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = null,
                            indication = null,
                            onClick = {
                                onEvent(OnboardingEvent.OnSaveOnboardingState)
                            }
                        ),
                    text = "Skip",
                    style = GameTimeTheme.Typography.captionRegular,
                    fontWeight = FontWeight.W700,
                    color = GameTimeTheme.ColorScheme.accentInActive,
                    textAlign = TextAlign.Center,
                    textDecoration = TextDecoration.Underline
                )
            }

            Spacer(modifier = Modifier.height(if (pagerState.currentPage == 2) 38.dp else 71.dp))

            Pagination(
                countPage = pagerState.pageCount,
                currentPage = pagerState.currentPage
            )
        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun OnboardingPreview() {
    GameTimeTheme {
        OnboardingScreen(onEvent = {})
    }
}
