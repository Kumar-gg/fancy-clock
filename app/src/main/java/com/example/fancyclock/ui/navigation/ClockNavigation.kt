package com.example.fancyclock.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Timer10
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fancyclock.theme.ClockTheme
import com.example.fancyclock.theme.FancyClockTheme
import com.example.fancyclock.theme.ThemeCategory
import com.example.fancyclock.theme.Themes
import com.example.fancyclock.ui.components.CategoryPill
import com.example.fancyclock.ui.components.ThemePreviewCard
import com.example.fancyclock.ui.screens.AlarmScreen
import com.example.fancyclock.ui.screens.StopwatchScreen
import com.example.fancyclock.ui.screens.TimerScreen
import com.example.fancyclock.ui.screens.WorldClockScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Alarms : Screen("alarms", "Alarm", Icons.Filled.Alarm)
    object WorldClock : Screen("world_clock", "World", Icons.Filled.Language)
    object Timer : Screen("timer", "Timer", Icons.Filled.Timer)
    object Stopwatch : Screen("stopwatch", "Watch", Icons.Filled.Timer10)
}

private val items = listOf(
    Screen.Alarms,
    Screen.WorldClock,
    Screen.Timer,
    Screen.Stopwatch
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClockAppNavigation(currentTheme: ClockTheme, onThemeChange: (ClockTheme) -> Unit) {
    val navController = rememberNavController()
    var showThemes by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Fancy Clock", style = FancyClockTheme.typography.title, color = FancyClockTheme.colors.primaryText)
                        Text(currentTheme.name, style = FancyClockTheme.typography.small, color = FancyClockTheme.colors.secondaryText)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = FancyClockTheme.colors.surface.copy(alpha = 0.72f)
                ),
                actions = {
                    IconButton(onClick = { showThemes = true }) {
                        Icon(Icons.Filled.Palette, contentDescription = "Themes", tint = FancyClockTheme.colors.accent)
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = FancyClockTheme.colors.surface.copy(alpha = 0.82f),
                contentColor = FancyClockTheme.colors.primaryText
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title, style = FancyClockTheme.typography.small) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = FancyClockTheme.colors.background,
                            unselectedIconColor = FancyClockTheme.colors.secondaryText,
                            selectedTextColor = FancyClockTheme.colors.accent,
                            unselectedTextColor = FancyClockTheme.colors.secondaryText,
                            indicatorColor = FancyClockTheme.colors.accent
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavHost(navController = navController, startDestination = Screen.Alarms.route) {
                composable(Screen.Alarms.route) { AlarmScreen() }
                composable(Screen.WorldClock.route) { WorldClockScreen() }
                composable(Screen.Timer.route) { TimerScreen() }
                composable(Screen.Stopwatch.route) { StopwatchScreen() }
            }
        }
    }

    if (showThemes) {
        ThemeGallerySheet(
            currentTheme = currentTheme,
            onThemeChange = onThemeChange,
            onDismiss = { showThemes = false }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ThemeGallerySheet(
    currentTheme: ClockTheme,
    onThemeChange: (ClockTheme) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf(currentTheme.category) }
    val visibleThemes = Themes.AllThemes.filter { it.category == selectedCategory }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = FancyClockTheme.colors.surface,
        contentColor = FancyClockTheme.colors.primaryText
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp)
                .padding(bottom = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Theme Engine", style = FancyClockTheme.typography.title, color = FancyClockTheme.colors.primaryText)
                    Text(
                        "Choose a category, then a prebuilt scene. Your clock, alarm, timer, and stopwatch all inherit it.",
                        style = FancyClockTheme.typography.body,
                        color = FancyClockTheme.colors.secondaryText
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close", tint = FancyClockTheme.colors.secondaryText)
                }
            }

            LazyRow(
                contentPadding = PaddingValues(vertical = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(ThemeCategory.values().toList()) { category ->
                    CategoryPill(
                        label = category.label,
                        selected = category == selectedCategory,
                        onClick = { selectedCategory = category }
                    )
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 12.dp)
            ) {
                items(visibleThemes) { theme ->
                    ThemePreviewCard(
                        theme = theme,
                        selected = theme.id == currentTheme.id,
                        onClick = {
                            onThemeChange(theme)
                            onDismiss()
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
