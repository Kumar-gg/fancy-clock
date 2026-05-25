package com.example.fancyclock.ui.screens

import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectVerticalDragGestures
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlarmAdd
import androidx.compose.material.icons.filled.AlarmOff
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Snooze
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fancyclock.theme.FancyClockTheme
import com.example.fancyclock.ui.components.CommandButton
import com.example.fancyclock.ui.components.GlassPanel
import com.example.fancyclock.ui.components.ThemeScene
import com.example.fancyclock.ui.components.ThemedAnalogClockPicker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlarmScreen() {
    var hour by remember { mutableStateOf(8) }
    var minute by remember { mutableStateOf(30) }
    var redAlarmEnabled by remember { mutableStateOf(true) }
    var snoozeEnabled by remember { mutableStateOf(false) }
    var alarmArmed by remember { mutableStateOf(false) }
    var showMathDemo by remember { mutableStateOf(false) }
    var musicProvider by remember { mutableStateOf("Spotify") }
    val pulse by animateFloatAsState(
        targetValue = if (alarmArmed) 1.035f else 1f,
        animationSpec = tween(420),
        label = "alarm_pulse"
    )

    ThemeScene(dim = 0.28f) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp)
                    .padding(bottom = 96.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                GlassPanel(modifier = Modifier.fillMaxWidth()) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Red Alarm", style = FancyClockTheme.typography.title, color = FancyClockTheme.colors.primaryText)
                            Text(
                                if (alarmArmed) "Armed with ${if (snoozeEnabled) "snooze" else "no snooze"}" else "Snooze is off by default",
                                style = FancyClockTheme.typography.small,
                                color = FancyClockTheme.colors.secondaryText
                            )
                        }
                        Icon(
                            imageVector = if (alarmArmed) Icons.Filled.AlarmAdd else Icons.Filled.AlarmOff,
                            contentDescription = null,
                            tint = if (alarmArmed) FancyClockTheme.colors.accent else FancyClockTheme.colors.secondaryText,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = String.format("%02d:%02d", hour, minute),
                        style = FancyClockTheme.typography.clockDisplay,
                        color = FancyClockTheme.colors.accent,
                        modifier = Modifier.scale(pulse)
                    )

                        Box(
                            modifier = Modifier
                                .height(310.dp)
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            ThemedAnalogClockPicker(
                                hour = hour,
                                minute = minute,
                                onTimeChanged = { h, m ->
                                    hour = h
                                    minute = m
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        TimeScrubber(
                            hour = hour,
                            minute = minute,
                            onHourDelta = { delta ->
                                val totalMinutes = Math.floorMod(hour * 60 + minute + delta * 60, 24 * 60)
                                hour = totalMinutes / 60
                                minute = totalMinutes % 60
                            },
                            onMinuteDelta = { delta ->
                                val totalMinutes = Math.floorMod(hour * 60 + minute + delta, 24 * 60)
                                hour = totalMinutes / 60
                                minute = totalMinutes % 60
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                GlassPanel(modifier = Modifier.fillMaxWidth()) {
                    Column {
                        ToggleLine(
                            title = "Snooze button",
                            subtitle = "Optional. Keep it off for a cleaner wake-up challenge.",
                            icon = Icons.Filled.Snooze,
                            checked = snoozeEnabled,
                            onCheckedChange = { snoozeEnabled = it }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        ToggleLine(
                            title = "Math dismiss",
                            subtitle = "Five single-digit numbers using addition and subtraction.",
                            icon = Icons.Filled.Calculate,
                            checked = redAlarmEnabled,
                            onCheckedChange = {
                                redAlarmEnabled = it
                                if (it) showMathDemo = true
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                GlassPanel(modifier = Modifier.fillMaxWidth()) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.MusicNote, contentDescription = null, tint = FancyClockTheme.colors.accent)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("After dismiss", style = FancyClockTheme.typography.body, color = FancyClockTheme.colors.primaryText)
                                Text("Launch a preselected track or playlist.", style = FancyClockTheme.typography.small, color = FancyClockTheme.colors.secondaryText)
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf("Spotify", "YouTube").forEach { provider ->
                                FilterChip(
                                    selected = musicProvider == provider,
                                    onClick = { musicProvider = provider },
                                    label = { Text(provider) }
                                )
                            }
                        }
                    }
                }

                AnimatedVisibility(visible = alarmArmed) {
                    Text(
                        text = "Alarm set for ${String.format("%02d:%02d", hour, minute)}. Weather and your $musicProvider selection appear after dismissal.",
                        color = FancyClockTheme.colors.primaryText,
                        style = FancyClockTheme.typography.body,
                        modifier = Modifier.padding(top = 14.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            GlassPanel(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(18.dp)
                    .fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CommandButton(
                        label = if (alarmArmed) "Turn Off" else "Set Alarm",
                        icon = if (alarmArmed) Icons.Filled.AlarmOff else Icons.Filled.AlarmAdd,
                        onClick = {
                            alarmArmed = !alarmArmed
                            playAlarmFeedback(alarmArmed)
                        },
                        tonal = alarmArmed,
                        modifier = Modifier.weight(1f)
                    )
                    CommandButton(
                        label = "Math Preview",
                        icon = Icons.Filled.Calculate,
                        onClick = { showMathDemo = true },
                        tonal = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (showMathDemo) {
            MathProblemDemoDialog(onDismiss = { showMathDemo = false })
        }
    }
}

@Composable
private fun ToggleLine(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Icon(icon, contentDescription = null, tint = FancyClockTheme.colors.accent)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(title, color = FancyClockTheme.colors.primaryText, style = FancyClockTheme.typography.body)
                Text(subtitle, color = FancyClockTheme.colors.secondaryText, style = FancyClockTheme.typography.small)
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = FancyClockTheme.colors.background,
                checkedTrackColor = FancyClockTheme.colors.accent,
                uncheckedThumbColor = FancyClockTheme.colors.secondaryText,
                uncheckedTrackColor = FancyClockTheme.colors.surface
            )
        )
    }
}

@Composable
private fun TimeScrubber(
    hour: Int,
    minute: Int,
    onHourDelta: (Int) -> Unit,
    onMinuteDelta: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ScrubControl(
            label = "Hour",
            value = String.format("%02d", hour),
            onDelta = onHourDelta,
            modifier = Modifier.weight(1f)
        )
        ScrubControl(
            label = "Minute",
            value = String.format("%02d", minute),
            onDelta = onMinuteDelta,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun ScrubControl(
    label: String,
    value: String,
    onDelta: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = FancyClockTheme.colors
    Box(
        modifier = modifier
            .height(78.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(colors.surface.copy(alpha = 0.58f))
            .border(1.dp, colors.primaryText.copy(alpha = 0.14f), RoundedCornerShape(8.dp))
            .pointerInput(label) {
                var dragRemainder = 0f
                detectVerticalDragGestures(
                    onDragStart = { dragRemainder = 0f },
                    onVerticalDrag = { change, dragAmount ->
                        change.consume()
                        dragRemainder += dragAmount
                        val ticks = (dragRemainder / 18f).toInt()
                        if (ticks != 0) {
                            onDelta(-ticks)
                            dragRemainder -= ticks * 18f
                        }
                    }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Filled.KeyboardArrowUp,
                contentDescription = null,
                tint = colors.accent.copy(alpha = 0.82f),
                modifier = Modifier.size(18.dp)
            )
            Text(label, style = FancyClockTheme.typography.small, color = colors.secondaryText)
            Text(value, style = FancyClockTheme.typography.title, color = colors.primaryText)
            Icon(
                imageVector = Icons.Filled.KeyboardArrowDown,
                contentDescription = null,
                tint = colors.secondaryText.copy(alpha = 0.74f),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun MathProblemDemoDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FancyClockTheme.colors.surface,
        title = {
            Text(
                "Dismiss Challenge",
                color = FancyClockTheme.colors.accent,
                style = FancyClockTheme.typography.title
            )
        },
        text = {
            Column {
                Text(
                    "The alarm asks one neat single-digit addition/subtraction question before dismissal.",
                    color = FancyClockTheme.colors.primaryText,
                    style = FancyClockTheme.typography.body
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "6 + 1 + 8 - 9 + 5 = ?",
                    color = FancyClockTheme.colors.accent,
                    style = FancyClockTheme.typography.clockDisplay.copy(fontSize = 30.sp)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Got it", color = FancyClockTheme.colors.accent)
            }
        }
    )
}

private fun playAlarmFeedback(armed: Boolean) {
    runCatching {
        val tone = ToneGenerator(AudioManager.STREAM_MUSIC, 38)
        if (armed) {
            tone.startTone(ToneGenerator.TONE_PROP_ACK, 90)
            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({ tone.startTone(ToneGenerator.TONE_PROP_BEEP2, 110) }, 130)
        } else {
            tone.startTone(ToneGenerator.TONE_PROP_NACK, 150)
        }
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({ tone.release() }, 420)
    }
}
