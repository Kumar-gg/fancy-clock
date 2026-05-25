package com.example.fancyclock.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

data class ClockThemeColors(
    val background: Color,
    val surface: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val accent: Color,
    val clockFaceBackground: Color,
    val clockHandHour: Color,
    val clockHandMinute: Color,
    val clockHandSecond: Color,
    val tickMark: Color
)

enum class ThemeCategory(val label: String) {
    Minimal("Minimal"),
    Glass("Glass"),
    Cyberpunk("Cyberpunk"),
    RetroFuture("Retro Future"),
    FantasyGaming("Gaming"),
    Cityscape("Cityscape")
}

enum class SceneStyle {
    NeonGrid,
    GoldenTree,
    SoftStudio,
    GlassAurora,
    SolarBloom,
    TokyoRain,
    LunarStation,
    CitySkyline,
    MarbleMonument,
    SynthwaveDunes,
    ArcaneLibrary,
    DeepOcean
}

data class ClockThemeTypography(
    val clockDisplay: TextStyle,
    val title: TextStyle,
    val body: TextStyle,
    val small: TextStyle
)

data class ClockTheme(
    val id: String,
    val name: String,
    val category: ThemeCategory = ThemeCategory.Cyberpunk,
    val tagline: String = "",
    val description: String = "",
    val sceneStyle: SceneStyle = SceneStyle.NeonGrid,
    val gradients: List<Color> = emptyList(),
    val glowColors: List<Color> = emptyList(),
    val animationSpeed: Float = 1f,
    val glassOpacity: Float = 0.18f,
    val colors: ClockThemeColors,
    val typography: ClockThemeTypography,
    val backgroundImageRes: Int? = null,
    val clockFaceImageRes: Int? = null
)

val LocalClockTheme: ProvidableCompositionLocal<ClockTheme> = staticCompositionLocalOf {
    error("No ClockTheme provided")
}

object FancyClockTheme {
    val colors: ClockThemeColors
        @Composable
        get() = LocalClockTheme.current.colors

    val typography: ClockThemeTypography
        @Composable
        get() = LocalClockTheme.current.typography
        
    val current: ClockTheme
        @Composable
        get() = LocalClockTheme.current
}

@Composable
fun ProvideClockTheme(
    theme: ClockTheme,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalClockTheme provides theme,
        content = content
    )
}
