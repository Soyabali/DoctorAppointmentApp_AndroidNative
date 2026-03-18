package com.example.hrms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.hrms.navigation.AppNavHost
import com.example.hrms.ui.theme.HrmsTheme
import com.example.hrms.ui.theme.rememberThemeState

/**
 * MainActivity is the single entry point of the app.
 *
 * It keeps the app theme state at the top level
 * and lets AppNavHost handle all screen navigation.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val themeState = rememberThemeState()

            HrmsTheme(darkTheme = themeState.isDarkTheme) {
                AppNavHost(
                    isDarkTheme = themeState.isDarkTheme,
                    onThemeToggle = themeState::toggleTheme,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
