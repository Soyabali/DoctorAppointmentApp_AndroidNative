package com.example.hrms.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

/**
 * ThemeState manages dark/light theme toggle state.
 * This stays simple for beginners and survives basic recreation.
 */
class ThemeState(
    private val darkThemeState: MutableState<Boolean>
) {
    var isDarkTheme by darkThemeState
        private set

    fun toggleTheme() {
        isDarkTheme = !isDarkTheme
    }
}

/**
 * rememberThemeState creates and remembers a ThemeState across recompositions.
 */
@Composable
fun rememberThemeState(): ThemeState {
    val isDarkTheme = rememberSaveable { mutableStateOf(false) }
    return remember(isDarkTheme) { ThemeState(isDarkTheme) }
}
