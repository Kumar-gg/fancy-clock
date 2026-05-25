package com.example.fancyclock

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fancyclock.theme.FancyClockTheme
import com.example.fancyclock.theme.ProvideClockTheme
import com.example.fancyclock.theme.Themes
import com.example.fancyclock.ui.components.GlassPanel
import com.example.fancyclock.ui.components.ThemeScene
import com.example.fancyclock.utils.MathProblemGenerator
import com.example.fancyclock.utils.PostAlarmActions
import android.widget.Toast

class AlarmTriggerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Ensure the activity shows over the lock screen and turns the screen on
        window.addFlags(
            WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
            WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD or
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON or
            WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
        )

        setContent {
            ProvideClockTheme(theme = Themes.Default) {
                AlarmTriggerScreen(
                    onDismiss = {
                        finish()
                    },
                    onMusicIntent = {
                        PostAlarmActions.launchMusicIntent(this)
                    },
                    onShowWeather = { weatherMsg ->
                        Toast.makeText(this, weatherMsg, Toast.LENGTH_LONG).show()
                    }
                )
            }
        }
    }
}

@Composable
fun AlarmTriggerScreen(onDismiss: () -> Unit, onMusicIntent: () -> Unit, onShowWeather: (String) -> Unit) {
    val mathProblem = remember { MathProblemGenerator.generateRedAlarmProblem() }
    var userInput by remember { mutableStateOf("") }
    var errorState by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        ThemeScene(dim = 0.34f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                GlassPanel(modifier = Modifier.fillMaxWidth()) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "WAKE UP",
                            style = FancyClockTheme.typography.clockDisplay.copy(fontSize = 54.sp),
                            color = FancyClockTheme.colors.accent,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Text(
                            text = "Solve to dismiss. Weather and music unlock after this.",
                            style = FancyClockTheme.typography.body,
                            color = FancyClockTheme.colors.primaryText
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "${mathProblem.displayString} = ?",
                            style = FancyClockTheme.typography.clockDisplay.copy(fontSize = 36.sp),
                            color = FancyClockTheme.colors.clockHandHour
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        OutlinedTextField(
                            value = userInput,
                            onValueChange = {
                                userInput = it
                                errorState = false
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            textStyle = FancyClockTheme.typography.title.copy(color = FancyClockTheme.colors.primaryText),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = FancyClockTheme.colors.accent,
                                unfocusedBorderColor = FancyClockTheme.colors.secondaryText,
                                focusedTextColor = FancyClockTheme.colors.primaryText,
                                unfocusedTextColor = FancyClockTheme.colors.primaryText
                            ),
                            isError = errorState,
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        if (errorState) {
                            Text(
                                text = "Incorrect, try again.",
                                color = FancyClockTheme.colors.accent,
                                style = FancyClockTheme.typography.small,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                val inputInt = userInput.toIntOrNull()
                                if (inputInt == mathProblem.correctAnswer) {
                                    val weatherMsg = PostAlarmActions.fetchWeatherAndGetMessage()
                                    onShowWeather(weatherMsg)
                                    onMusicIntent()
                                    onDismiss()
                                } else {
                                    errorState = true
                                    userInput = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = FancyClockTheme.colors.accent,
                                contentColor = FancyClockTheme.colors.background
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Filled.Check, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Dismiss")
                        }
                    }
                }
            }
        }
    }
}
