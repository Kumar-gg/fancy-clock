package com.example.fancyclock.utils

import android.content.Context
import android.content.Intent
import android.net.Uri

object PostAlarmActions {
    
    // Stub for OpenWeatherMap integration
    fun fetchWeatherAndGetMessage(): String {
        // In a real implementation, this would make a network call to api.openweathermap.org
        // and format the string based on the response.
        return "It's sunny outside, expect rains later."
    }

    fun launchMusicIntent(context: Context, preferSpotify: Boolean = true) {
        try {
            if (preferSpotify) {
                // Try launching Spotify
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("spotify:user:spotify:playlist:37i9dQZF1DXcBWIGoYBM5M") // Today's Top Hits stub
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            } else {
                // Try launching YouTube Music
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse("https://music.youtube.com/")
                    setPackage("com.google.android.apps.youtube.music")
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            }
        } catch (e: Exception) {
            // Fallback if app is not installed
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://open.spotify.com/")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(browserIntent)
        }
    }
}
