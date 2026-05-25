package com.example.fancyclock.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fancyclock.theme.ClockTheme
import com.example.fancyclock.theme.FancyClockTheme
import com.example.fancyclock.theme.ProvideClockTheme
import com.example.fancyclock.theme.Themes
import com.example.fancyclock.ui.components.GlassPanel
import com.example.fancyclock.ui.components.ThemeScene
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

data class City(val name: String, val country: String, val timeZone: String, val weatherHint: String)

private val worldCities = listOf(
    City("Agra", "India", "Asia/Kolkata", "Marble dawn, warm haze"),
    City("New York", "United States", "America/New_York", "Blue-hour skyline"),
    City("Tokyo", "Japan", "Asia/Tokyo", "Rain-lit neon streets"),
    City("London", "United Kingdom", "Europe/London", "Glass, mist, and river light"),
    City("Dubai", "United Arab Emirates", "Asia/Dubai", "Desert chrome horizon"),
    City("Sydney", "Australia", "Australia/Sydney", "Harbor morning glow")
)

@Composable
fun WorldClockScreen() {
    var selectedCity by remember { mutableStateOf(worldCities.first()) }
    val cityTheme = Themes.forCity("${selectedCity.name} ${selectedCity.country}")

    ProvideClockTheme(theme = cityTheme) {
        ThemeScene(theme = cityTheme, dim = 0.26f) {
            CityWallpaper(city = selectedCity, modifier = Modifier.fillMaxSize())
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            ) {
                CityHero(city = selectedCity, theme = cityTheme)
                Spacer(modifier = Modifier.height(14.dp))
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(worldCities) { city ->
                        CityCard(
                            city = city,
                            selected = city == selectedCity,
                            onClick = { selectedCity = city }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CityHero(city: City, theme: ClockTheme) {
    GlassPanel(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Public, contentDescription = null, tint = FancyClockTheme.colors.accent)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("World Clock", style = FancyClockTheme.typography.title, color = FancyClockTheme.colors.primaryText)
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(city.name, style = FancyClockTheme.typography.clockDisplay.copy(fontSize = 48.sp), color = FancyClockTheme.colors.accent)
                Text("${city.country} - ${theme.name}", style = FancyClockTheme.typography.body, color = FancyClockTheme.colors.primaryText)
                Text(city.weatherHint, style = FancyClockTheme.typography.small, color = FancyClockTheme.colors.secondaryText)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(currentCityTime(city.timeZone, "HH:mm"), style = FancyClockTheme.typography.clockDisplay.copy(fontSize = 38.sp), color = FancyClockTheme.colors.primaryText)
                Text(currentCityTime(city.timeZone, "EEE, MMM d"), style = FancyClockTheme.typography.small, color = FancyClockTheme.colors.secondaryText)
            }
        }
    }
}

@Composable
private fun CityCard(city: City, selected: Boolean, onClick: () -> Unit) {
    val theme = Themes.forCity("${city.name} ${city.country}")
    Card(
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) FancyClockTheme.colors.accent else FancyClockTheme.colors.primaryText.copy(alpha = 0.14f)
        ),
        colors = CardDefaults.cardColors(containerColor = FancyClockTheme.colors.surface.copy(alpha = if (selected) 0.86f else 0.54f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(42.dp)) {
                    Icon(
                        imageVector = if (selected) Icons.Filled.WbSunny else Icons.Filled.LocationCity,
                        contentDescription = null,
                        tint = theme.colors.accent,
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(city.name, style = FancyClockTheme.typography.body, color = FancyClockTheme.colors.primaryText)
                    Text("${city.country} - ${theme.name}", style = FancyClockTheme.typography.small, color = FancyClockTheme.colors.secondaryText)
                }
            }
            Text(
                text = currentCityTime(city.timeZone, "HH:mm"),
                style = FancyClockTheme.typography.clockDisplay.copy(fontSize = 30.sp),
                color = if (selected) FancyClockTheme.colors.accent else FancyClockTheme.colors.primaryText
            )
        }
    }
}

@Composable
private fun currentCityTime(timeZone: String, pattern: String): String {
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            now = System.currentTimeMillis()
            delay(1000)
        }
    }
    val timeFormat = remember(pattern, timeZone) {
        SimpleDateFormat(pattern, Locale.getDefault()).apply {
            this.timeZone = TimeZone.getTimeZone(timeZone)
        }
    }
    return timeFormat.format(Date(now))
}

@Composable
private fun CityWallpaper(city: City, modifier: Modifier = Modifier) {
    val colors = FancyClockTheme.colors
    Canvas(modifier = modifier) {
        when (city.name) {
            "Agra" -> drawAgraWallpaper(colors.accent, colors.primaryText)
            "New York" -> drawNewYorkWallpaper(colors.accent, colors.primaryText)
            "Tokyo" -> drawTokyoWallpaper(colors.accent, colors.clockHandHour)
            "London" -> drawLondonWallpaper(colors.accent, colors.primaryText)
            "Dubai" -> drawDubaiWallpaper(colors.accent, colors.clockHandSecond)
            "Sydney" -> drawSydneyWallpaper(colors.accent, colors.primaryText)
            else -> drawNewYorkWallpaper(colors.accent, colors.primaryText)
        }
    }
}

private fun DrawScope.drawAgraWallpaper(accent: Color, marble: Color) {
    val baseY = size.height * 0.78f
    val cx = size.width * 0.5f
    val wall = marble.copy(alpha = 0.18f)
    drawRect(wall, Offset(size.width * 0.08f, baseY), Size(size.width * 0.84f, size.height * 0.08f))
    drawRect(wall, Offset(size.width * 0.24f, baseY - size.height * 0.12f), Size(size.width * 0.52f, size.height * 0.12f))
    drawCircle(wall, size.width * 0.16f, Offset(cx, baseY - size.height * 0.12f))
    drawRect(Color.Black.copy(alpha = 0.18f), Offset(cx - size.width * 0.16f, baseY - size.height * 0.12f), Size(size.width * 0.32f, size.height * 0.14f))
    repeat(4) { i ->
        val x = size.width * (0.15f + i * 0.235f)
        drawLine(wall, Offset(x, baseY), Offset(x, baseY - size.height * 0.32f), 14f, StrokeCap.Round)
        drawCircle(wall, size.width * 0.028f, Offset(x, baseY - size.height * 0.34f))
    }
    drawLine(accent.copy(alpha = 0.22f), Offset(size.width * 0.08f, baseY + 20f), Offset(size.width * 0.92f, baseY - 12f), 3f, StrokeCap.Round)
}

private fun DrawScope.drawNewYorkWallpaper(accent: Color, light: Color) {
    val ground = size.height * 0.75f
    val widths = listOf(0.08f, 0.12f, 0.07f, 0.13f, 0.09f, 0.16f, 0.08f, 0.11f)
    var x = size.width * 0.04f
    widths.forEachIndexed { i, frac ->
        val w = size.width * frac
        val h = size.height * (0.16f + ((i * 37) % 6) * 0.045f)
        drawRect(light.copy(alpha = 0.13f), Offset(x, ground - h), Size(w, h))
        repeat(4) { col ->
            drawLine(accent.copy(alpha = 0.14f), Offset(x + w * (0.2f + col * 0.18f), ground - h + 16f), Offset(x + w * (0.2f + col * 0.18f), ground - 16f), 2f)
        }
        x += w + size.width * 0.018f
    }
    drawLine(accent.copy(alpha = 0.2f), Offset(size.width * 0.12f, ground - size.height * 0.18f), Offset(size.width * 0.42f, ground + size.height * 0.04f), 2f)
    drawLine(accent.copy(alpha = 0.2f), Offset(size.width * 0.42f, ground + size.height * 0.04f), Offset(size.width * 0.74f, ground - size.height * 0.12f), 2f)
}

private fun DrawScope.drawTokyoWallpaper(accent: Color, cyan: Color) {
    val ground = size.height * 0.78f
    drawLine(cyan.copy(alpha = 0.18f), Offset(size.width * 0.5f, ground), Offset(size.width * 0.62f, size.height * 0.24f), 7f, StrokeCap.Round)
    drawLine(cyan.copy(alpha = 0.18f), Offset(size.width * 0.5f, ground), Offset(size.width * 0.38f, size.height * 0.24f), 7f, StrokeCap.Round)
    repeat(5) { i ->
        val y = size.height * (0.34f + i * 0.075f)
        drawLine(accent.copy(alpha = 0.2f), Offset(size.width * 0.34f, y), Offset(size.width * 0.66f, y), 4f, StrokeCap.Round)
    }
    repeat(7) { i ->
        val left = size.width * (0.06f + i * 0.13f)
        val top = size.height * (0.26f + (i % 3) * 0.08f)
        drawRoundRect((if (i % 2 == 0) accent else cyan).copy(alpha = 0.14f), Offset(left, top), Size(size.width * 0.055f, size.height * 0.28f))
    }
}

private fun DrawScope.drawLondonWallpaper(accent: Color, light: Color) {
    val ground = size.height * 0.76f
    drawRoundRect(light.copy(alpha = 0.15f), Offset(size.width * 0.11f, ground - size.height * 0.28f), Size(size.width * 0.12f, size.height * 0.28f))
    drawCircle(accent.copy(alpha = 0.18f), size.width * 0.04f, Offset(size.width * 0.17f, ground - size.height * 0.21f), style = Stroke(3f))
    drawLine(light.copy(alpha = 0.13f), Offset(size.width * 0.17f, ground - size.height * 0.28f), Offset(size.width * 0.17f, ground - size.height * 0.36f), 4f, StrokeCap.Round)
    repeat(2) { tower ->
        val x = size.width * (0.55f + tower * 0.22f)
        drawRoundRect(light.copy(alpha = 0.13f), Offset(x, ground - size.height * 0.22f), Size(size.width * 0.08f, size.height * 0.22f))
    }
    drawLine(accent.copy(alpha = 0.18f), Offset(size.width * 0.48f, ground - size.height * 0.1f), Offset(size.width * 0.88f, ground - size.height * 0.1f), 5f, StrokeCap.Round)
}

private fun DrawScope.drawDubaiWallpaper(accent: Color, neon: Color) {
    val ground = size.height * 0.8f
    val x = size.width * 0.52f
    val spire = Path().apply {
        moveTo(x, size.height * 0.18f)
        lineTo(x + size.width * 0.05f, ground)
        lineTo(x - size.width * 0.055f, ground)
        close()
    }
    drawPath(spire, accent.copy(alpha = 0.17f))
    repeat(6) { i ->
        val left = size.width * (0.08f + i * 0.13f)
        val h = size.height * (0.12f + (i % 4) * 0.045f)
        drawRoundRect(neon.copy(alpha = 0.12f), Offset(left, ground - h), Size(size.width * 0.08f, h))
    }
    drawLine(accent.copy(alpha = 0.22f), Offset(size.width * 0.05f, ground), Offset(size.width * 0.95f, ground - size.height * 0.06f), 3f, StrokeCap.Round)
}

private fun DrawScope.drawSydneyWallpaper(accent: Color, light: Color) {
    val baseY = size.height * 0.77f
    repeat(4) { i ->
        val left = size.width * (0.2f + i * 0.11f)
        val sail = Path().apply {
            moveTo(left, baseY)
            cubicTo(left + size.width * 0.05f, baseY - size.height * (0.16f + i * 0.025f), left + size.width * 0.14f, baseY - size.height * 0.12f, left + size.width * 0.17f, baseY)
            close()
        }
        drawPath(sail, light.copy(alpha = 0.16f))
    }
    drawLine(accent.copy(alpha = 0.2f), Offset(size.width * 0.12f, baseY + 10f), Offset(size.width * 0.88f, baseY + 2f), 4f, StrokeCap.Round)
}
