package com.example.fancyclock.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.fancyclock.theme.FancyClockTheme
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ThemedAnalogClockPicker(
    hour: Int,
    minute: Int,
    onTimeChanged: (hour: Int, minute: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val themeColors = FancyClockTheme.colors
    val clockTheme = FancyClockTheme.current

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .aspectRatio(1f)
            .padding(16.dp)
            .pointerInput(Unit) {
                var startTotalMinutes = 0
                var lastDegrees = 0.0
                var accumulatedDegrees = 0.0

                fun degreesFor(position: Offset): Double {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val angle = atan2(
                        y = position.y - center.y,
                        x = position.x - center.x
                    )
                    var degrees = Math.toDegrees(angle.toDouble()) + 90.0
                    if (degrees < 0) degrees += 360.0
                    return degrees
                }

                fun shortestDelta(from: Double, to: Double): Double {
                    var delta = to - from
                    if (delta > 180.0) delta -= 360.0
                    if (delta < -180.0) delta += 360.0
                    return delta
                }

                detectDragGestures(
                    onDragStart = { position ->
                        startTotalMinutes = hour * 60 + minute
                        lastDegrees = degreesFor(position)
                        accumulatedDegrees = 0.0
                    },
                    onDragEnd = {},
                    onDragCancel = {}
                ) { change, _ ->
                    val degrees = degreesFor(change.position)
                    accumulatedDegrees += shortestDelta(lastDegrees, degrees)
                    lastDegrees = degrees

                    val totalMinutes = Math.floorMod(
                        startTotalMinutes + (accumulatedDegrees / 6.0).toInt(),
                        24 * 60
                    )
                    val newHour = totalMinutes / 60
                    val newMinute = totalMinutes % 60

                    if (newMinute != minute || newHour != hour) {
                        onTimeChanged(newHour, newMinute)
                    }
                }
            }
    ) {
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.minDimension / 2

        drawPremiumClockFace(clockTheme, center, radius)

        // Draw Tick Marks
        for (i in 0 until 60) {
            val angle = Math.toRadians((i * 6.0) - 90.0)
            val lineLength = if (i % 5 == 0) radius * 0.13f else radius * 0.045f
            val startRadius = radius - lineLength
            val startX = center.x + (startRadius * cos(angle)).toFloat()
            val startY = center.y + (startRadius * sin(angle)).toFloat()
            val endX = center.x + (radius * cos(angle)).toFloat()
            val endY = center.y + (radius * sin(angle)).toFloat()

            drawLine(
                color = themeColors.tickMark,
                start = Offset(startX, startY),
                end = Offset(endX, endY),
                strokeWidth = if (i % 5 == 0) 3.5f else 1.6f,
                cap = StrokeCap.Round
            )
        }

        drawCircle(
            color = themeColors.accent.copy(alpha = 0.12f),
            radius = radius * 0.56f,
            center = center
        )

        // Draw Hour Hand
        val hourAngle = Math.toRadians(((hour % 12 + minute / 60.0) * 30.0) - 90.0)
        val hourHandLength = radius * 0.5f
        drawLine(
            color = themeColors.clockHandHour,
            start = center,
            end = Offset(
                x = center.x + (hourHandLength * cos(hourAngle)).toFloat(),
                y = center.y + (hourHandLength * sin(hourAngle)).toFloat()
            ),
            strokeWidth = 12f,
            cap = StrokeCap.Round
        )

        // Draw Minute Hand
        val minuteAngle = Math.toRadians((minute * 6.0) - 90.0)
        val minuteHandLength = radius * 0.7f
        drawLine(
            color = themeColors.clockHandMinute,
            start = center,
            end = Offset(
                x = center.x + (minuteHandLength * cos(minuteAngle)).toFloat(),
                y = center.y + (minuteHandLength * sin(minuteAngle)).toFloat()
            ),
            strokeWidth = 8f,
            cap = StrokeCap.Round
        )

        // Draw Center Point
        drawCircle(
            color = themeColors.accent,
            radius = 12f,
            center = center
        )
    }
}
