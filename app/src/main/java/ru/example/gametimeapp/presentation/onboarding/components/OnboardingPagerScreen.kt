package ru.example.gametimeapp.presentation.onboarding.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.example.gametimeapp.presentation.onboarding.OnboardingPage
import ru.example.uikit.ui.theme.GameTimeTheme


/**
 * шаблон для приветсвенного экрана
 * Дата создания: 11.12.2026
 * @param page данные страницы
 */
@Composable
fun OnboardingPagerScreen(
    page: OnboardingPage
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.fillMaxWidth()
            .padding(top = page.top, start = page.left, end = page.right)) {
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .size(width = page.width, height = page.height),
                painter = painterResource(page.image),
                contentDescription = null
            )
        }
        Spacer(modifier = Modifier.height(page.bottom))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 75.dp)

        ) {
            Text(
                text = page.title,
                style = GameTimeTheme.Typography.title1ExtraBold,
                fontWeight = FontWeight.W700,
                textAlign = TextAlign.Center,
                color = GameTimeTheme.ColorScheme.accentInActive
            )
            Spacer(modifier = Modifier.height(36.dp))
            Text(
                text = page.description,
                style = GameTimeTheme.Typography.captionRegular,
                textAlign = TextAlign.Center
            )
        }
    }


}

@Preview(showSystemUi = true)
@Composable
fun OnboardingPagerPreview() {
    OnboardingPagerScreen(page = OnboardingPage.Second)
}