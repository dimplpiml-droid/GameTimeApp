package ru.example.gametimeapp.presentation.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel
import ru.example.gametimeapp.R
import ru.example.gametimeapp.comon.util.ObserveAsEvents
import ru.example.gametimeapp.presentation.navigation.Route
import ru.example.uikit.ui.theme.GameTimeTheme

/**
 * Экран  Splash
 * Дата создания: 10.12.2026
 * @param viewModel ViewModel экрана Splash
 */
@Composable
fun SplashRoot(
    onNavigate: (Route) -> Unit,
    viewModel: SplashViewModel = koinViewModel()
) {
    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is SplashEvent.OnNavigate -> {
                onNavigate(event.route)
            }
        }
    }
    SplashScreen()
}


@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = GameTimeTheme.ColorScheme.accent
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier.size(173.91.dp, 100.85.dp),
            imageVector = ImageVector.vectorResource(R.drawable.ic_logo),
            contentDescription = null,
            tint = GameTimeTheme.ColorScheme.onAccent
        )
        Image(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            painter = painterResource(R.drawable.img_splash_graphics),
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
    }

}


@Composable
@Preview(showSystemUi = true)
fun SplashScreenPreview() {
    GameTimeTheme {
        SplashScreen()
    }
}