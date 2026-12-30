package com.ahemon.streamui.data

import com.ahemon.streamui.ui.theme.ThemeMode

enum class SubtitleStyle { CLASSIC, BOLD, OUTLINE }
enum class DownloadQuality { SD, HD, FULL_HD }

/**
 * Everything the Settings screen controls. Held in memory for this UI
 * scaffold; persist with DataStore when wiring up the full app.
 */
data class AppSettings(
    // App settings
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val useSystemColors: Boolean = true,
    // Watching preferences
    val subtitleSizeSp: Float = 16f,
    val subtitleStyle: SubtitleStyle = SubtitleStyle.CLASSIC,
    val autoplayNext: Boolean = true,
    val playbackSpeed: Float = 1.0f,
    val skipIntro: Boolean = false,
    // Getting videos (downloads & storage)
    val downloadQuality: DownloadQuality = DownloadQuality.HD,
    val wifiOnlyDownloads: Boolean = true,
    // User profile
    val profileName: String = "Emon"
)
