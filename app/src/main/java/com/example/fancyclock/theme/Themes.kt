package com.example.fancyclock.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.fancyclock.R
import java.util.Locale

object Themes {

    private val defaultTypography = ClockThemeTypography(
        clockDisplay = TextStyle(
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 62.sp,
            letterSpacing = 0.sp
        ),
        title = TextStyle(
            fontWeight = FontWeight.SemiBold,
            fontSize = 22.sp,
            letterSpacing = 0.sp
        ),
        body = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp,
            letterSpacing = 0.sp
        ),
        small = TextStyle(
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            letterSpacing = 0.sp
        )
    )

    private fun colors(
        background: Color,
        surface: Color,
        primaryText: Color,
        secondaryText: Color,
        accent: Color,
        hour: Color,
        minute: Color = hour,
        second: Color = accent,
        tick: Color = secondaryText
    ) = ClockThemeColors(
        background = background,
        surface = surface,
        primaryText = primaryText,
        secondaryText = secondaryText,
        accent = accent,
        clockFaceBackground = surface.copy(alpha = 0.42f),
        clockHandHour = hour,
        clockHandMinute = minute,
        clockHandSecond = second,
        tickMark = tick
    )

    val Cyberpunk = ClockTheme(
        id = "cyberpunk",
        name = "Night City Neon",
        category = ThemeCategory.Cyberpunk,
        tagline = "Rain, chrome, restless color.",
        description = "A high-contrast neon grid with animated city-light motion.",
        sceneStyle = SceneStyle.NeonGrid,
        gradients = listOf(Color(0xFF070711), Color(0xFF171123), Color(0xFF250716)),
        glowColors = listOf(Color(0xFF00E5FF), Color(0xFFFF1E7A), Color(0xFFFCEE09)),
        animationSpeed = 1.35f,
        glassOpacity = 0.16f,
        colors = colors(
            background = Color(0xFF070711),
            surface = Color(0xFF161625),
            primaryText = Color(0xFFEFF7FF),
            secondaryText = Color(0xFF92A0B8),
            accent = Color(0xFFFF1E7A),
            hour = Color(0xFF00E5FF),
            minute = Color(0xFFFF1E7A),
            second = Color(0xFFFCEE09),
            tick = Color(0xFF69718A)
        ),
        typography = defaultTypography.copy(
            clockDisplay = defaultTypography.clockDisplay.copy(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Black
            )
        ),
        backgroundImageRes = R.drawable.cyberpunk_bg,
        clockFaceImageRes = R.drawable.cyberpunk_dial
    )

    val FantasyElden = ClockTheme(
        id = "fantasy_elden",
        name = "World Tree Relic",
        category = ThemeCategory.FantasyGaming,
        tagline = "Ancient gold over quiet ruins.",
        description = "A fantasy clock built around a luminous mythic tree and rune-like dial.",
        sceneStyle = SceneStyle.GoldenTree,
        gradients = listOf(Color(0xFF100E0A), Color(0xFF251D12), Color(0xFF44330E)),
        glowColors = listOf(Color(0xFFE7C35E), Color(0xFF7CC56A), Color(0xFFB63D2B)),
        animationSpeed = 0.82f,
        glassOpacity = 0.2f,
        colors = colors(
            background = Color(0xFF100E0A),
            surface = Color(0xFF211A12),
            primaryText = Color(0xFFF0E3C2),
            secondaryText = Color(0xFFB7A071),
            accent = Color(0xFFE7C35E),
            hour = Color(0xFFE7C35E),
            minute = Color(0xFFFFD983),
            second = Color(0xFFB63D2B),
            tick = Color(0xFF8B7448)
        ),
        typography = defaultTypography.copy(
            clockDisplay = defaultTypography.clockDisplay.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium
            )
        ),
        backgroundImageRes = R.drawable.elden_bg,
        clockFaceImageRes = R.drawable.elden_dial
    )

    val MinimalCat = ClockTheme(
        id = "minimal_cat",
        name = "Warm Studio",
        category = ThemeCategory.Minimal,
        tagline = "Soft, quiet, precise.",
        description = "A clean clock for focus sessions with gentle warmth and light motion.",
        sceneStyle = SceneStyle.SoftStudio,
        gradients = listOf(Color(0xFFFAF7F1), Color(0xFFF0F7F6), Color(0xFFFFEEE6)),
        glowColors = listOf(Color(0xFFE79E8D), Color(0xFF62A7A0)),
        animationSpeed = 0.55f,
        glassOpacity = 0.62f,
        colors = colors(
            background = Color(0xFFFAF7F1),
            surface = Color(0xFFFFFFFF),
            primaryText = Color(0xFF282826),
            secondaryText = Color(0xFF7D8581),
            accent = Color(0xFFD77968),
            hour = Color(0xFF2F4542),
            minute = Color(0xFF2F4542),
            second = Color(0xFFD77968),
            tick = Color(0xFFC9D0CB)
        ),
        typography = defaultTypography.copy(
            clockDisplay = defaultTypography.clockDisplay.copy(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Light
            )
        ),
        backgroundImageRes = R.drawable.cat_bg,
        clockFaceImageRes = R.drawable.cat_dial
    )

    val GlassAurora = ClockTheme(
        id = "glass_aurora",
        name = "Aurora Glass",
        category = ThemeCategory.Glass,
        tagline = "Frosted glass and polar light.",
        description = "Layered translucent surfaces with slow aurora ribbons.",
        sceneStyle = SceneStyle.GlassAurora,
        gradients = listOf(Color(0xFF07121A), Color(0xFF16313B), Color(0xFF1C2444)),
        glowColors = listOf(Color(0xFF7EF7D4), Color(0xFF91B4FF), Color(0xFFFFB5DD)),
        animationSpeed = 0.72f,
        glassOpacity = 0.24f,
        colors = colors(
            background = Color(0xFF07121A),
            surface = Color(0xFF14313A),
            primaryText = Color(0xFFEAFDF8),
            secondaryText = Color(0xFFA4C5CB),
            accent = Color(0xFF7EF7D4),
            hour = Color(0xFFEAFDF8),
            minute = Color(0xFF91B4FF),
            second = Color(0xFFFFB5DD),
            tick = Color(0xFF7BA8AB)
        ),
        typography = defaultTypography
    )

    val SolarBloom = ClockTheme(
        id = "solar_bloom",
        name = "Solar Bloom",
        category = ThemeCategory.RetroFuture,
        tagline = "Optimistic city, warm machinery.",
        description = "A bright retro-future dial with animated garden-tech traces.",
        sceneStyle = SceneStyle.SolarBloom,
        gradients = listOf(Color(0xFF08251F), Color(0xFF164536), Color(0xFFFFD17A)),
        glowColors = listOf(Color(0xFFFFD166), Color(0xFF46DFA7), Color(0xFFFF6B6B)),
        animationSpeed = 0.8f,
        glassOpacity = 0.32f,
        colors = colors(
            background = Color(0xFF08251F),
            surface = Color(0xFF12382F),
            primaryText = Color(0xFFFFF8DE),
            secondaryText = Color(0xFFAAD8C5),
            accent = Color(0xFFFFD166),
            hour = Color(0xFFFFF8DE),
            minute = Color(0xFF46DFA7),
            second = Color(0xFFFF6B6B),
            tick = Color(0xFF75B89B)
        ),
        typography = defaultTypography
    )

    val TokyoRain = ClockTheme(
        id = "tokyo_rain",
        name = "Tokyo Rain",
        category = ThemeCategory.Cityscape,
        tagline = "Wet asphalt, sign glow, late trains.",
        description = "A city theme that reacts well to night and rainy backgrounds.",
        sceneStyle = SceneStyle.TokyoRain,
        gradients = listOf(Color(0xFF05070D), Color(0xFF111C2B), Color(0xFF30122C)),
        glowColors = listOf(Color(0xFFFF4E9E), Color(0xFF21E6FF), Color(0xFFFFE156)),
        animationSpeed = 1.55f,
        glassOpacity = 0.18f,
        colors = colors(
            background = Color(0xFF05070D),
            surface = Color(0xFF101725),
            primaryText = Color(0xFFF5FAFF),
            secondaryText = Color(0xFF8FA6BC),
            accent = Color(0xFFFF4E9E),
            hour = Color(0xFF21E6FF),
            minute = Color(0xFFFF4E9E),
            second = Color(0xFFFFE156),
            tick = Color(0xFF5C718A)
        ),
        typography = defaultTypography
    )

    val LunarStation = ClockTheme(
        id = "lunar_station",
        name = "Lunar Station",
        category = ThemeCategory.Minimal,
        tagline = "Clean orbital calm.",
        description = "A restrained monochrome sci-fi clock with instrument-panel details.",
        sceneStyle = SceneStyle.LunarStation,
        gradients = listOf(Color(0xFF070A0E), Color(0xFF171D25), Color(0xFF26313A)),
        glowColors = listOf(Color(0xFFE8EEF5), Color(0xFF70D6FF)),
        animationSpeed = 0.45f,
        glassOpacity = 0.2f,
        colors = colors(
            background = Color(0xFF070A0E),
            surface = Color(0xFF171D25),
            primaryText = Color(0xFFE8EEF5),
            secondaryText = Color(0xFF9AA8B4),
            accent = Color(0xFF70D6FF),
            hour = Color(0xFFE8EEF5),
            minute = Color(0xFFBBD1DF),
            second = Color(0xFF70D6FF),
            tick = Color(0xFF627482)
        ),
        typography = defaultTypography
    )

    val NewYorkSkyline = ClockTheme(
        id = "new_york_skyline",
        name = "New York Skyline",
        category = ThemeCategory.Cityscape,
        tagline = "Glass towers at blue hour.",
        description = "A world-clock cityscape tuned for New York and other dense skylines.",
        sceneStyle = SceneStyle.CitySkyline,
        gradients = listOf(Color(0xFF07131F), Color(0xFF173B5E), Color(0xFFFFA15C)),
        glowColors = listOf(Color(0xFFFFA15C), Color(0xFF73D2FF)),
        animationSpeed = 0.62f,
        glassOpacity = 0.22f,
        colors = colors(
            background = Color(0xFF07131F),
            surface = Color(0xFF132B40),
            primaryText = Color(0xFFF3F8FF),
            secondaryText = Color(0xFFA6B8C6),
            accent = Color(0xFFFFA15C),
            hour = Color(0xFFF3F8FF),
            minute = Color(0xFF73D2FF),
            second = Color(0xFFFFA15C),
            tick = Color(0xFF70879A)
        ),
        typography = defaultTypography
    )

    val AgraMonument = ClockTheme(
        id = "agra_monument",
        name = "Agra Moonstone",
        category = ThemeCategory.Cityscape,
        tagline = "White marble, dawn haze.",
        description = "A monument-inspired city theme for Agra and marble landmarks.",
        sceneStyle = SceneStyle.MarbleMonument,
        gradients = listOf(Color(0xFF171925), Color(0xFF3A4660), Color(0xFFFFD9B0)),
        glowColors = listOf(Color(0xFFFFD9B0), Color(0xFFE9F3F5), Color(0xFF8DC7C8)),
        animationSpeed = 0.48f,
        glassOpacity = 0.28f,
        colors = colors(
            background = Color(0xFF171925),
            surface = Color(0xFF273248),
            primaryText = Color(0xFFF9F3E7),
            secondaryText = Color(0xFFBFC7CA),
            accent = Color(0xFFFFD9B0),
            hour = Color(0xFFE9F3F5),
            minute = Color(0xFFFFD9B0),
            second = Color(0xFF8DC7C8),
            tick = Color(0xFFA6B1BA)
        ),
        typography = defaultTypography.copy(
            clockDisplay = defaultTypography.clockDisplay.copy(fontFamily = FontFamily.Serif)
        )
    )

    val SynthwaveDunes = ClockTheme(
        id = "synthwave_dunes",
        name = "Synthwave Dunes",
        category = ThemeCategory.RetroFuture,
        tagline = "Desert chrome and hot horizons.",
        description = "A kinetic sunset grid made for louder widgets and timers.",
        sceneStyle = SceneStyle.SynthwaveDunes,
        gradients = listOf(Color(0xFF120817), Color(0xFF401446), Color(0xFFFF7A45)),
        glowColors = listOf(Color(0xFFFF7A45), Color(0xFFFF3CAC), Color(0xFF22D1EE)),
        animationSpeed = 1.05f,
        glassOpacity = 0.2f,
        colors = colors(
            background = Color(0xFF120817),
            surface = Color(0xFF24102E),
            primaryText = Color(0xFFFFF3EA),
            secondaryText = Color(0xFFC8A8C7),
            accent = Color(0xFFFF7A45),
            hour = Color(0xFFFFF3EA),
            minute = Color(0xFFFF3CAC),
            second = Color(0xFF22D1EE),
            tick = Color(0xFF8E6C90)
        ),
        typography = defaultTypography
    )

    val ArcaneLibrary = ClockTheme(
        id = "arcane_library",
        name = "Arcane Library",
        category = ThemeCategory.FantasyGaming,
        tagline = "Spellwork, brass, and old paper.",
        description = "An RPG-inspired study theme with moving rune traces and warm highlights.",
        sceneStyle = SceneStyle.ArcaneLibrary,
        gradients = listOf(Color(0xFF160D16), Color(0xFF2D1C2A), Color(0xFF6D4A24)),
        glowColors = listOf(Color(0xFFFFC857), Color(0xFFB084F5), Color(0xFF5EEAD4)),
        animationSpeed = 0.64f,
        glassOpacity = 0.24f,
        colors = colors(
            background = Color(0xFF160D16),
            surface = Color(0xFF2D1C2A),
            primaryText = Color(0xFFFFF0D0),
            secondaryText = Color(0xFFC8A77C),
            accent = Color(0xFFFFC857),
            hour = Color(0xFFFFC857),
            minute = Color(0xFFB084F5),
            second = Color(0xFF5EEAD4),
            tick = Color(0xFF92714F)
        ),
        typography = defaultTypography.copy(
            clockDisplay = defaultTypography.clockDisplay.copy(fontFamily = FontFamily.Serif)
        )
    )

    val DeepOcean = ClockTheme(
        id = "deep_ocean",
        name = "Abyssal Glass",
        category = ThemeCategory.Glass,
        tagline = "Submerged light, quiet depth.",
        description = "A dark glassmorphism theme with slow current lines and crisp contrast.",
        sceneStyle = SceneStyle.DeepOcean,
        gradients = listOf(Color(0xFF021015), Color(0xFF06313C), Color(0xFF0A5A65)),
        glowColors = listOf(Color(0xFF4DFFDF), Color(0xFF78AFFF), Color(0xFFE6FFF9)),
        animationSpeed = 0.58f,
        glassOpacity = 0.24f,
        colors = colors(
            background = Color(0xFF021015),
            surface = Color(0xFF082A32),
            primaryText = Color(0xFFE6FFF9),
            secondaryText = Color(0xFF88B8BD),
            accent = Color(0xFF4DFFDF),
            hour = Color(0xFFE6FFF9),
            minute = Color(0xFF78AFFF),
            second = Color(0xFF4DFFDF),
            tick = Color(0xFF578A91)
        ),
        typography = defaultTypography
    )

    val AllThemes = listOf(
        Cyberpunk,
        FantasyElden,
        MinimalCat,
        GlassAurora,
        SolarBloom,
        TokyoRain,
        LunarStation,
        NewYorkSkyline,
        AgraMonument,
        SynthwaveDunes,
        ArcaneLibrary,
        DeepOcean
    )

    val Default = Cyberpunk

    fun forCity(city: String): ClockTheme {
        val normalized = city.lowercase(Locale.getDefault())
        return when {
            "agra" in normalized || "delhi" in normalized || "india" in normalized -> AgraMonument
            "new york" in normalized || "brooklyn" in normalized || "manhattan" in normalized -> NewYorkSkyline
            "tokyo" in normalized || "osaka" in normalized || "japan" in normalized -> TokyoRain
            "london" in normalized || "paris" in normalized || "europe" in normalized -> GlassAurora
            "dubai" in normalized || "desert" in normalized -> SynthwaveDunes
            else -> CitySkylineFallback
        }
    }

    private val CitySkylineFallback: ClockTheme
        get() = NewYorkSkyline
}
