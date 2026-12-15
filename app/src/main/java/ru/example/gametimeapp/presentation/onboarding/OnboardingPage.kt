package ru.example.gametimeapp.presentation.onboarding

import androidx.annotation.DrawableRes
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ru.example.gametimeapp.R

/**
 *
 * Дата создания: 11.12.2026
 *
 */
sealed class OnboardingPage(
    @DrawableRes
    val image: Int,
    val title: String,
    val description: String,
    val width: Dp,
    val height: Dp,
    val top: Dp,
    val left: Dp,
    val bottom: Dp ,
    val right: Dp
) {
    data object First : OnboardingPage(
        image = R.drawable.img_onboarding_first,
        title = "Get Paid! Playing Video Game",
        description = "Earn points and real cash when you win a battle with no delay in cashing out",
        width = 327.dp,
        height = 232.dp,
        top = 164.dp,
        left = 68.dp,
        bottom = 35.dp,
        right = 0.dp
    )

    data object Second : OnboardingPage(
        image = R.drawable.img_onboarding_second,
        title = "Schedule Games With Friends",
        description = "Easily create an upcoming event and get ready for battle. Yeah! real combat fella.",
        width = 348.dp,
        height = 233.dp,
        top = 163.dp,
        left = 27.dp,
        bottom = 35.dp,
        right = 0.dp
    )

    data object Third : OnboardingPage(
        image = R.drawable.img_onboarding_third,
        title = "Text, Audio and Video Chat",
        description = "Intuitive real life experience on mobile. Chat with fellow gamers before and after combat for free!",
        width = 316.dp,
        height = 294.dp,
        top = 144.dp,
        left = 30.dp,
        right = 29.dp,
        bottom = 0.dp
    )
}