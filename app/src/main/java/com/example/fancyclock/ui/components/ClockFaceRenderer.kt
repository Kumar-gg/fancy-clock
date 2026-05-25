package com.example.fancyclock.ui.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.fancyclock.theme.ClockTheme
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawPremiumClockFace(
    theme: ClockTheme,
    center: Offset,
    radius: Float,
    showDigitalCore: Boolean = false,
    digitalText: String? = null
) {
    when (theme.id) {
        "cyberpunk" -> drawCyberpunkFace(theme, center, radius, showDigitalCore, digitalText)
        "minimal_cat" -> drawCatStudioFace(theme, center, radius)
        else -> drawDefaultPremiumFace(theme, center, radius)
    }
}

private fun DrawScope.drawCyberpunkFace(
    theme: ClockTheme,
    center: Offset,
    radius: Float,
    showDigitalCore: Boolean,
    digitalText: String?
) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                theme.colors.surface.copy(alpha = 0.72f),
                theme.colors.background.copy(alpha = 0.96f)
            ),
            center = center,
            radius = radius
        ),
        radius = radius,
        center = center
    )

    repeat(4) { ring ->
        drawCircle(
            color = if (ring % 2 == 0) theme.colors.clockHandHour.copy(alpha = 0.36f) else theme.colors.clockHandSecond.copy(alpha = 0.28f),
            radius = radius * (0.72f + ring * 0.07f),
            center = center,
            style = Stroke(width = if (ring == 3) 2.4f else 1.2f)
        )
    }

    repeat(96) { i ->
        val angle = ((i * 360f / 96f) - 90f).toRadians()
        val major = i % 8 == 0
        val color = when {
            i % 16 < 8 -> theme.colors.clockHandHour
            else -> theme.colors.clockHandSecond
        }.copy(alpha = if (major) 0.82f else 0.42f)
        drawLine(
            color = color,
            start = center.pointAt(radius * if (major) 0.78f else 0.86f, angle),
            end = center.pointAt(radius * 0.95f, angle),
            strokeWidth = if (major) 4f else 1.6f,
            cap = StrokeCap.Round
        )
    }

    repeat(18) { i ->
        val angle = ((i * 20f) - 90f).toRadians()
        val start = center.pointAt(radius * 0.42f, angle)
        val end = center.pointAt(radius * 0.64f, angle + ((i % 3) - 1) * 0.08f)
        drawLine(
            color = theme.colors.clockHandHour.copy(alpha = 0.14f),
            start = start,
            end = end,
            strokeWidth = 1.2f,
            cap = StrokeCap.Round
        )
    }

    drawCircle(theme.colors.background.copy(alpha = 0.7f), radius * 0.44f, center)
    drawCircle(theme.colors.clockHandHour.copy(alpha = 0.18f), radius * 0.44f, center, style = Stroke(width = 2f))

    if (showDigitalCore && digitalText != null) {
        val block = Path().apply {
            moveTo(center.x - radius * 0.34f, center.y - radius * 0.11f)
            lineTo(center.x + radius * 0.36f, center.y - radius * 0.11f)
            lineTo(center.x + radius * 0.3f, center.y + radius * 0.13f)
            lineTo(center.x - radius * 0.39f, center.y + radius * 0.13f)
            close()
        }
        drawPath(block, theme.colors.clockHandHour.copy(alpha = 0.11f))
    }
}

private fun DrawScope.drawCatStudioFace(theme: ClockTheme, center: Offset, radius: Float) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.96f),
                theme.colors.clockFaceBackground.copy(alpha = 0.96f)
            ),
            center = center,
            radius = radius
        ),
        radius = radius,
        center = center
    )
    drawCircle(theme.colors.primaryText.copy(alpha = 0.08f), radius, center, style = Stroke(width = 3f))
    drawCircle(theme.colors.accent.copy(alpha = 0.2f), radius * 0.78f, center, style = Stroke(width = 2f))

    repeat(12) { i ->
        val angle = ((i * 30f) - 90f).toRadians()
        drawLine(
            color = theme.colors.primaryText.copy(alpha = if (i % 3 == 0) 0.55f else 0.28f),
            start = center.pointAt(radius * 0.79f, angle),
            end = center.pointAt(radius * 0.91f, angle),
            strokeWidth = if (i % 3 == 0) 5f else 3f,
            cap = StrokeCap.Round
        )
    }

    val leftEar = Path().apply {
        moveTo(center.x - radius * 0.52f, center.y - radius * 0.58f)
        lineTo(center.x - radius * 0.36f, center.y - radius * 0.94f)
        lineTo(center.x - radius * 0.18f, center.y - radius * 0.61f)
        close()
    }
    val rightEar = Path().apply {
        moveTo(center.x + radius * 0.52f, center.y - radius * 0.58f)
        lineTo(center.x + radius * 0.36f, center.y - radius * 0.94f)
        lineTo(center.x + radius * 0.18f, center.y - radius * 0.61f)
        close()
    }
    drawPath(leftEar, theme.colors.accent.copy(alpha = 0.18f))
    drawPath(rightEar, theme.colors.accent.copy(alpha = 0.18f))

    repeat(3) { i ->
        val y = center.y + radius * (-0.04f + i * 0.08f)
        drawLine(theme.colors.secondaryText.copy(alpha = 0.28f), Offset(center.x - radius * 0.48f, y), Offset(center.x - radius * 0.2f, y - radius * 0.04f), 2f, StrokeCap.Round)
        drawLine(theme.colors.secondaryText.copy(alpha = 0.28f), Offset(center.x + radius * 0.48f, y), Offset(center.x + radius * 0.2f, y - radius * 0.04f), 2f, StrokeCap.Round)
    }
}

private fun DrawScope.drawDefaultPremiumFace(theme: ClockTheme, center: Offset, radius: Float) {
    drawCircle(theme.colors.clockFaceBackground.copy(alpha = 0.86f), radius, center)
    drawCircle(theme.colors.primaryText.copy(alpha = 0.12f), radius, center, style = Stroke(width = 2.4f))
    drawCircle(theme.colors.accent.copy(alpha = 0.2f), radius * 0.72f, center, style = Stroke(width = 1.6f))
}

fun Float.toRadians(): Float = (this / 180f * PI).toFloat()

fun Offset.pointAt(distance: Float, angle: Float): Offset {
    return Offset(
        x = x + cos(angle) * distance,
        y = y + sin(angle) * distance
    )
}
