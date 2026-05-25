package com.example.fancyclock.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fancyclock.theme.FancyClockTheme
import com.example.fancyclock.ui.components.ThemeScene
import com.example.fancyclock.ui.components.drawPremiumClockFace
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun TimerScreen() {
    TimerLikeScreen(
        title = "Timer",
        subtitle = "A sweeping dial with millisecond precision under five minutes."
    )
}

@Composable
fun TimerLikeScreen(title: String, subtitle: String) {
    var isRunning by remember { mutableStateOf(false) }
    var elapsedMillis by remember { mutableStateOf(0L) }

    LaunchedEffect(isRunning) {
        val startTime = System.currentTimeMillis() - elapsedMillis
        while (isRunning) {
            elapsedMillis = System.currentTimeMillis() - startTime
            delay(16)
        }
    }

    ThemeScene(dim = 0.3f) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 10.dp)
            ) {
                Text(title, style = FancyClockTheme.typography.title, color = FancyClockTheme.colors.primaryText)
                Text(subtitle, style = FancyClockTheme.typography.small, color = FancyClockTheme.colors.secondaryText)
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                ThemedTimerDial(elapsedMillis = elapsedMillis)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        isRunning = false
                        elapsedMillis = 0L
                    },
                    modifier = Modifier.size(64.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.RestartAlt,
                        contentDescription = "Reset",
                        tint = FancyClockTheme.colors.secondaryText,
                        modifier = Modifier.size(34.dp)
                    )
                }

                FloatingActionButton(
                    onClick = { isRunning = !isRunning },
                    containerColor = FancyClockTheme.colors.accent,
                    contentColor = FancyClockTheme.colors.background,
                    modifier = Modifier.size(82.dp)
                ) {
                    Icon(
                        imageVector = if (isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (isRunning) "Pause" else "Play",
                        modifier = Modifier.size(46.dp)
                    )
                }

                Spacer(modifier = Modifier.size(64.dp))
            }
        }
    }
}

@Composable
fun ThemedTimerDial(elapsedMillis: Long) {
    val showMillis = elapsedMillis < 5 * 60 * 1000
    val clockTheme = FancyClockTheme.current
    val themeColors = clockTheme.colors
    val typography = clockTheme.typography

    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = size.minDimension * 0.44f

            drawPremiumClockFace(clockTheme, center, radius)

            repeat(60) { i ->
                val angle = Math.toRadians((i * 6.0) - 90.0)
                val longTick = i % 5 == 0
                val start = radius * if (longTick) 0.8f else 0.88f
                drawLine(
                    color = if (longTick) themeColors.primaryText.copy(alpha = 0.42f) else themeColors.tickMark.copy(alpha = 0.42f),
                    start = Offset(center.x + start * cos(angle).toFloat(), center.y + start * sin(angle).toFloat()),
                    end = Offset(center.x + radius * 0.94f * cos(angle).toFloat(), center.y + radius * 0.94f * sin(angle).toFloat()),
                    strokeWidth = if (longTick) 3f else 1.5f,
                    cap = StrokeCap.Round
                )
            }

            val secondAngle = Math.toRadians(((elapsedMillis % 60000) / 60000.0 * 360.0) - 90.0)
            val minuteAngle = Math.toRadians((((elapsedMillis / 60000.0) % 60.0) / 60.0 * 360.0) - 90.0)
            drawLine(
                color = themeColors.clockHandMinute.copy(alpha = 0.62f),
                start = center,
                end = Offset(center.x + radius * 0.54f * cos(minuteAngle).toFloat(), center.y + radius * 0.54f * sin(minuteAngle).toFloat()),
                strokeWidth = 9f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = themeColors.clockHandSecond,
                start = center,
                end = Offset(center.x + radius * 0.82f * cos(secondAngle).toFloat(), center.y + radius * 0.82f * sin(secondAngle).toFloat()),
                strokeWidth = 5f,
                cap = StrokeCap.Round
            )
            drawCircle(themeColors.accent, 12f, center)
        }

        Crossfade(targetState = showMillis, label = "timer_format_crossfade") { showingMillis ->
            val text = if (showingMillis) {
                val mins = (elapsedMillis / 60000) % 60
                val secs = (elapsedMillis / 1000) % 60
                val ms = (elapsedMillis % 1000) / 10
                String.format("%02d:%02d:%02d", mins, secs, ms)
            } else {
                val hours = elapsedMillis / 3600000
                val mins = (elapsedMillis / 60000) % 60
                val secs = (elapsedMillis / 1000) % 60
                String.format("%02d:%02d:%02d", hours, mins, secs)
            }
            Text(
                text = text,
                style = typography.clockDisplay.copy(fontSize = if (showingMillis) 44.sp else 48.sp),
                color = themeColors.primaryText
            )
        }
    }
}
