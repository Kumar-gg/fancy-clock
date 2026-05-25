package com.example.fancyclock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.fancyclock.theme.ProvideClockTheme
import com.example.fancyclock.theme.Themes
import com.example.fancyclock.ui.navigation.ClockAppNavigation
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var currentTheme by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(Themes.Default) }
            ProvideClockTheme(theme = currentTheme) {
                ClockAppNavigation(
                    currentTheme = currentTheme,
                    onThemeChange = { currentTheme = it }
                )
            }
        }
    }
}
