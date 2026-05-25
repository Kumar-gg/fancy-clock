package com.example.fancyclock.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fancyclock.theme.ClockTheme
import com.example.fancyclock.theme.FancyClockTheme
import com.example.fancyclock.theme.SceneStyle
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ThemeScene(
    modifier: Modifier = Modifier,
    theme: ClockTheme = FancyClockTheme.current,
    dim: Float = 0.22f,
    content: @Composable BoxScope.() -> Unit
) {
    val transition = rememberInfiniteTransition(label = "theme_scene")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween((14000 / theme.animationSpeed.coerceAtLeast(0.25f)).toInt()),
            repeatMode = RepeatMode.Restart
        ),
        label = "scene_phase"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(theme.colors.background)
    ) {
        if (theme.backgroundImageRes != null) {
            Image(
                painter = painterResource(id = theme.backgroundImageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawThemeBackdrop(theme, phase)
            drawRect(Color.Black.copy(alpha = dim))
        }
        content()
    }
}

@Composable
fun GlassPanel(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val theme = FancyClockTheme.current
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(theme.colors.surface.copy(alpha = theme.glassOpacity))
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    listOf(
                        theme.colors.primaryText.copy(alpha = 0.28f),
                        theme.colors.accent.copy(alpha = 0.2f),
                        Color.Transparent
                    )
                ),
                shape = RoundedCornerShape(8.dp)
            )
            .padding(16.dp),
        content = content
    )
}

@Composable
fun CommandButton(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tonal: Boolean = false
) {
    val colors = FancyClockTheme.colors
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (tonal) colors.surface.copy(alpha = 0.78f) else colors.accent,
            contentColor = if (tonal) colors.primaryText else colors.background
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = modifier.height(52.dp)
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemePreviewCard(
    theme: ClockTheme,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) theme.colors.accent else theme.colors.primaryText.copy(alpha = 0.18f)
        ),
        colors = CardDefaults.cardColors(containerColor = theme.colors.surface.copy(alpha = 0.9f)),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .height(118.dp)
                .fillMaxWidth()
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawThemeBackdrop(theme, phase = 0.35f)
                drawRect(Color.Black.copy(alpha = 0.12f))
            }
            MiniDial(
                theme = theme,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 14.dp)
                    .size(72.dp)
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
                    .fillMaxWidth(0.68f)
            ) {
                Text(
                    theme.name,
                    color = theme.colors.primaryText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    theme.tagline,
                    color = theme.colors.secondaryText,
                    fontSize = 11.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun CategoryPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = FancyClockTheme.colors
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        color = if (selected) colors.accent else colors.surface.copy(alpha = 0.62f),
        contentColor = if (selected) colors.background else colors.primaryText,
        border = BorderStroke(1.dp, colors.primaryText.copy(alpha = if (selected) 0f else 0.16f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
            maxLines = 1
        )
    }
}

@Composable
private fun MiniDial(theme: ClockTheme, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension / 2f
        drawCircle(theme.colors.clockFaceBackground.copy(alpha = 0.86f), radius, center)
        repeat(12) { i ->
            val angle = ((i * 30f) - 90f).toRadians()
            drawLine(
                color = theme.colors.tickMark,
                start = center.pointAt(radius * 0.76f, angle),
                end = center.pointAt(radius * 0.9f, angle),
                strokeWidth = 2.5f,
                cap = StrokeCap.Round
            )
        }
        drawLine(theme.colors.clockHandHour, center, center.pointAt(radius * 0.42f, (-42f).toRadians()), 7f, StrokeCap.Round)
        drawLine(theme.colors.clockHandMinute, center, center.pointAt(radius * 0.64f, (-138f).toRadians()), 5f, StrokeCap.Round)
        drawCircle(theme.colors.accent, radius * 0.08f, center)
    }
}

private fun DrawScope.drawThemeBackdrop(theme: ClockTheme, phase: Float) {
    val gradient = if (theme.gradients.isNotEmpty()) theme.gradients else listOf(theme.colors.background, theme.colors.surface)
    drawRect(
        Brush.linearGradient(
            colors = gradient,
            start = Offset(0f, 0f),
            end = Offset(size.width, size.height)
        )
    )
    when (theme.sceneStyle) {
        SceneStyle.NeonGrid -> drawNeonGrid(theme, phase)
        SceneStyle.GoldenTree -> drawGoldenTree(theme, phase)
        SceneStyle.SoftStudio -> drawSoftStudio(theme, phase)
        SceneStyle.GlassAurora -> drawAurora(theme, phase)
        SceneStyle.SolarBloom -> drawSolarBloom(theme, phase)
        SceneStyle.TokyoRain -> drawTokyoRain(theme, phase)
        SceneStyle.LunarStation -> drawLunarStation(theme, phase)
        SceneStyle.CitySkyline -> drawCitySkyline(theme, phase)
        SceneStyle.MarbleMonument -> drawMarbleMonument(theme, phase)
        SceneStyle.SynthwaveDunes -> drawSynthwaveDunes(theme, phase)
        SceneStyle.ArcaneLibrary -> drawArcaneLibrary(theme, phase)
        SceneStyle.DeepOcean -> drawDeepOcean(theme, phase)
    }
}

private fun DrawScope.drawNeonGrid(theme: ClockTheme, phase: Float) {
    val horizon = size.height * 0.58f
    val accent = theme.colors.accent
    for (i in 0..10) {
        val y = horizon + i * i * size.height * 0.006f + phase * 14f
        drawLine(accent.copy(alpha = 0.22f), Offset(0f, y), Offset(size.width, y), 1.2f)
    }
    for (i in -8..8) {
        val x = size.width / 2f + i * size.width * 0.08f
        drawLine(theme.colors.clockHandHour.copy(alpha = 0.2f), Offset(size.width / 2f, horizon), Offset(x, size.height), 1.1f)
    }
    repeat(9) { i ->
        val w = size.width / 13f
        val h = size.height * (0.12f + ((i % 4) * 0.035f))
        val left = i * w * 1.42f
        drawRect(theme.colors.surface.copy(alpha = 0.58f), Offset(left, horizon - h), Size(w, h))
        drawLine(theme.colors.clockHandHour.copy(alpha = 0.42f), Offset(left, horizon - h), Offset(left + w, horizon - h), 2f)
    }
}

private fun DrawScope.drawGoldenTree(theme: ClockTheme, phase: Float) {
    val base = Offset(size.width * 0.5f, size.height * 0.82f)
    val top = Offset(size.width * 0.5f, size.height * 0.18f)
    drawLine(theme.colors.accent.copy(alpha = 0.62f), base, top, size.width * 0.024f, StrokeCap.Round)
    repeat(12) { i ->
        val side = if (i % 2 == 0) -1f else 1f
        val y = size.height * (0.28f + i * 0.038f)
        val branchStart = Offset(size.width * 0.5f, y)
        val branchEnd = Offset(size.width * (0.5f + side * (0.14f + i * 0.012f)), y - size.height * (0.08f + (i % 3) * 0.02f))
        drawLine(theme.colors.accent.copy(alpha = 0.48f), branchStart, branchEnd, 4f, StrokeCap.Round)
    }
    repeat(9) { i ->
        val radius = size.width * (0.18f + (i % 3) * 0.04f)
        val cx = size.width * (0.5f + cos(i + phase * PI).toFloat() * 0.08f)
        val cy = size.height * (0.2f + (i % 4) * 0.065f)
        drawCircle(theme.glowColors.first().copy(alpha = 0.055f), radius, Offset(cx, cy))
    }
}

private fun DrawScope.drawSoftStudio(theme: ClockTheme, phase: Float) {
    val line = theme.colors.secondaryText.copy(alpha = 0.12f)
    for (i in 0..8) drawLine(line, Offset(0f, size.height * i / 8f), Offset(size.width, size.height * i / 8f), 1f)
    for (i in 0..5) drawLine(line, Offset(size.width * i / 5f, 0f), Offset(size.width * i / 5f, size.height), 1f)
    drawRoundRect(theme.colors.accent.copy(alpha = 0.13f), Offset(size.width * 0.1f, size.height * (0.18f + phase * 0.02f)), Size(size.width * 0.42f, size.height * 0.2f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(18f))
    drawRoundRect(theme.colors.clockHandHour.copy(alpha = 0.1f), Offset(size.width * 0.45f, size.height * 0.62f), Size(size.width * 0.45f, size.height * 0.16f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(18f))
}

private fun DrawScope.drawAurora(theme: ClockTheme, phase: Float) {
    repeat(3) { band ->
        val path = Path()
        path.moveTo(0f, size.height * (0.25f + band * 0.12f))
        for (i in 0..8) {
            val x = size.width * i / 8f
            val y = size.height * (0.24f + band * 0.11f + sin((i + phase * 4f + band) * 0.9f).toFloat() * 0.09f)
            path.lineTo(x, y)
        }
        path.lineTo(size.width, size.height)
        path.lineTo(0f, size.height)
        path.close()
        drawPath(path, theme.glowColors[band % theme.glowColors.size].copy(alpha = 0.13f))
    }
}

private fun DrawScope.drawSolarBloom(theme: ClockTheme, phase: Float) {
    val center = Offset(size.width * 0.72f, size.height * 0.25f)
    repeat(28) { i ->
        val angle = ((i * 360f / 28f) + phase * 18f).toRadians()
        drawLine(theme.colors.accent.copy(alpha = 0.16f), center.pointAt(42f, angle), center.pointAt(size.width * 0.38f, angle), 2f)
    }
    repeat(8) { i ->
        val x = size.width * (i / 7f)
        drawLine(theme.colors.clockHandMinute.copy(alpha = 0.18f), Offset(x, size.height), Offset(x + size.width * 0.12f, size.height * 0.62f), 2f)
    }
}

private fun DrawScope.drawTokyoRain(theme: ClockTheme, phase: Float) {
    repeat(42) { i ->
        val x = ((i * 53f) + phase * 90f) % size.width
        val y = (i * 97f) % size.height
        drawLine(theme.colors.clockHandHour.copy(alpha = 0.22f), Offset(x, y), Offset(x - 22f, y + 70f), 2f)
    }
    repeat(7) { i ->
        val left = size.width * (0.08f + i * 0.13f)
        val top = size.height * (0.18f + (i % 3) * 0.08f)
        drawRoundRect(theme.glowColors[i % theme.glowColors.size].copy(alpha = 0.2f), Offset(left, top), Size(22f, size.height * 0.34f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(6f))
    }
}

private fun DrawScope.drawLunarStation(theme: ClockTheme, phase: Float) {
    val center = Offset(size.width * 0.56f, size.height * 0.44f)
    repeat(5) { i ->
        drawCircle(theme.colors.primaryText.copy(alpha = 0.06f + i * 0.025f), size.width * (0.12f + i * 0.08f), center, style = Stroke(1.4f))
    }
    drawLine(theme.colors.accent.copy(alpha = 0.35f), Offset(0f, size.height * (0.7f + phase * 0.02f)), Offset(size.width, size.height * 0.64f), 2f)
}

private fun DrawScope.drawCitySkyline(theme: ClockTheme, phase: Float) {
    val ground = size.height * 0.72f
    repeat(12) { i ->
        val w = size.width / 16f
        val h = size.height * (0.18f + ((i * 7) % 5) * 0.035f)
        val left = i * w * 1.35f
        drawRect(theme.colors.surface.copy(alpha = 0.7f), Offset(left, ground - h), Size(w, h))
        drawRect(theme.colors.accent.copy(alpha = 0.16f), Offset(left + w * 0.2f, ground - h + 12f), Size(w * 0.18f, h * 0.7f))
    }
    drawLine(theme.colors.accent.copy(alpha = 0.35f), Offset(0f, ground), Offset(size.width, ground - phase * 10f), 2f)
}

private fun DrawScope.drawMarbleMonument(theme: ClockTheme, phase: Float) {
    val baseY = size.height * 0.76f
    val centerX = size.width * 0.5f
    val marble = theme.colors.primaryText.copy(alpha = 0.22f)
    drawRect(marble, Offset(size.width * 0.24f, baseY - size.height * 0.12f), Size(size.width * 0.52f, size.height * 0.12f))
    drawCircle(marble, size.width * 0.13f, Offset(centerX, baseY - size.height * 0.12f))
    drawRect(theme.colors.background.copy(alpha = 0.55f), Offset(centerX - size.width * 0.13f, baseY - size.height * 0.12f), Size(size.width * 0.26f, size.height * 0.12f))
    repeat(4) { i ->
        val x = size.width * (0.18f + i * 0.21f)
        drawRoundRect(marble, Offset(x, baseY - size.height * 0.28f), Size(size.width * 0.035f, size.height * 0.28f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(20f))
    }
    drawLine(theme.colors.accent.copy(alpha = 0.3f), Offset(0f, baseY + phase * 8f), Offset(size.width, baseY - 18f), 2f)
}

private fun DrawScope.drawSynthwaveDunes(theme: ClockTheme, phase: Float) {
    val horizon = size.height * 0.55f
    repeat(14) { i ->
        val y = horizon + i * i * size.height * 0.006f
        drawLine(theme.colors.accent.copy(alpha = 0.18f), Offset(0f, y + phase * 8f), Offset(size.width, y), 1.4f)
    }
    repeat(4) { band ->
        val path = Path()
        path.moveTo(0f, size.height * (0.72f + band * 0.04f))
        for (i in 0..8) {
            path.lineTo(size.width * i / 8f, size.height * (0.66f + band * 0.05f + sin(i + phase * 3f).toFloat() * 0.03f))
        }
        path.lineTo(size.width, size.height)
        path.lineTo(0f, size.height)
        path.close()
        drawPath(path, theme.colors.surface.copy(alpha = 0.18f + band * 0.04f))
    }
}

private fun DrawScope.drawArcaneLibrary(theme: ClockTheme, phase: Float) {
    repeat(7) { i ->
        val x = size.width * (0.12f + i * 0.13f)
        drawLine(theme.colors.secondaryText.copy(alpha = 0.22f), Offset(x, size.height * 0.2f), Offset(x, size.height * 0.82f), 3f)
    }
    val center = Offset(size.width * 0.5f, size.height * 0.48f)
    repeat(3) { i ->
        drawCircle(theme.colors.accent.copy(alpha = 0.12f), size.width * (0.15f + i * 0.08f + phase * 0.01f), center, style = Stroke(2f))
    }
}

private fun DrawScope.drawDeepOcean(theme: ClockTheme, phase: Float) {
    repeat(6) { band ->
        val path = Path()
        val yBase = size.height * (0.22f + band * 0.11f)
        path.moveTo(0f, yBase)
        for (i in 0..10) {
            path.lineTo(size.width * i / 10f, yBase + sin(i * 0.8f + phase * 4f + band).toFloat() * size.height * 0.035f)
        }
        drawPath(path, theme.colors.accent.copy(alpha = 0.08f + band * 0.012f), style = Stroke(3f, cap = StrokeCap.Round))
    }
}
