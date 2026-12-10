package ru.example.gametimeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import ru.example.gametimeapp.presentation.navigation.NavigationRoot
import ru.example.uikit.ui.theme.GameTimeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GameTimeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    NavigationRoot()
                }
            }
        }
    }
}
