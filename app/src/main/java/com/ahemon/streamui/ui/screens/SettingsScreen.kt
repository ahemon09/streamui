package com.ahemon.streamui.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ahemon.streamui.data.AppSettings
import com.ahemon.streamui.data.DownloadQuality
import com.ahemon.streamui.data.SubtitleStyle
import com.ahemon.streamui.ui.theme.ThemeMode

/**
 * Sectioned settings: App settings, Watching preferences, Getting videos
 * (downloads & storage), User profile, System info.
 */
@Composable
fun SettingsScreen(
    settings: AppSettings,
    onSettingsChange: (AppSettings) -> Unit,
    downloadedCount: Int,
    onClearDownloads: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        item { SectionHeader("App settings") }
        item {
            ChoiceRow(
                title = "Theme",
                options = listOf("System", "Light", "Dark"),
                selected = when (settings.themeMode) {
                    ThemeMode.SYSTEM -> "System"
                    ThemeMode.LIGHT -> "Light"
                    ThemeMode.DARK -> "Dark"
                },
                onSelect = { label ->
                    onSettingsChange(
                        settings.copy(
                            themeMode = when (label) {
                                "Light" -> ThemeMode.LIGHT
                                "Dark" -> ThemeMode.DARK
                                else -> ThemeMode.SYSTEM
                            }
                        )
                    )
                }
            )
        }
        item {
            SwitchRow(
                title = "Use system colors",
                subtitle = "Match the app palette to your wallpaper",
                checked = settings.useSystemColors,
                onCheckedChange = { onSettingsChange(settings.copy(useSystemColors = it)) }
            )
        }

        item { SectionHeader("Watching preferences") }
        item {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text("Subtitle size", style = MaterialTheme.typography.titleSmall)
                Slider(
                    value = settings.subtitleSizeSp,
                    onValueChange = { onSettingsChange(settings.copy(subtitleSizeSp = it)) },
                    valueRange = 12f..28f,
                    steps = 7
                )
                // Live preview of the chosen subtitle styling
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Black)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Subtitle preview",
                        color = Color.White,
                        fontSize = settings.subtitleSizeSp.sp,
                        fontWeight = when (settings.subtitleStyle) {
                            SubtitleStyle.BOLD -> FontWeight.Bold
                            else -> FontWeight.Normal
                        }
                    )
                }
            }
        }
        item {
            ChoiceRow(
                title = "Subtitle style",
                options = listOf("Classic", "Bold", "Outline"),
                selected = when (settings.subtitleStyle) {
                    SubtitleStyle.CLASSIC -> "Classic"
                    SubtitleStyle.BOLD -> "Bold"
                    SubtitleStyle.OUTLINE -> "Outline"
                },
                onSelect = { label ->
                    onSettingsChange(
                        settings.copy(
                            subtitleStyle = when (label) {
                                "Bold" -> SubtitleStyle.BOLD
                                "Outline" -> SubtitleStyle.OUTLINE
                                else -> SubtitleStyle.CLASSIC
                            }
                        )
                    )
                }
            )
        }
        item {
            ChoiceRow(
                title = "Default playback speed",
                options = listOf("0.75x", "1x", "1.25x", "1.5x", "2x"),
                selected = when (settings.playbackSpeed) {
                    0.75f -> "0.75x"
                    1.25f -> "1.25x"
                    1.5f -> "1.5x"
                    2f -> "2x"
                    else -> "1x"
                },
                onSelect = { label ->
                    onSettingsChange(
                        settings.copy(
                            playbackSpeed = label.removeSuffix("x").toFloatOrNull() ?: 1f
                        )
                    )
                }
            )
        }
        item {
            SwitchRow(
                title = "Autoplay next episode",
                subtitle = "Start the next episode automatically",
                checked = settings.autoplayNext,
                onCheckedChange = { onSettingsChange(settings.copy(autoplayNext = it)) }
            )
        }
        item {
            SwitchRow(
                title = "Skip intro",
                subtitle = "Jump past opening credits when possible",
                checked = settings.skipIntro,
                onCheckedChange = { onSettingsChange(settings.copy(skipIntro = it)) }
            )
        }

        item { SectionHeader("Getting videos") }
        item {
            ChoiceRow(
                title = "Download quality",
                options = listOf("SD", "HD", "Full HD"),
                selected = when (settings.downloadQuality) {
                    DownloadQuality.SD -> "SD"
                    DownloadQuality.HD -> "HD"
                    DownloadQuality.FULL_HD -> "Full HD"
                },
                onSelect = { label ->
                    onSettingsChange(
                        settings.copy(
                            downloadQuality = when (label) {
                                "SD" -> DownloadQuality.SD
                                "Full HD" -> DownloadQuality.FULL_HD
                                else -> DownloadQuality.HD
                            }
                        )
                    )
                }
            )
        }
        item {
            SwitchRow(
                title = "Wi-Fi only downloads",
                subtitle = "Never download over mobile data",
                checked = settings.wifiOnlyDownloads,
                onCheckedChange = { onSettingsChange(settings.copy(wifiOnlyDownloads = it)) }
            )
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Downloaded videos", style = MaterialTheme.typography.titleSmall)
                    Text(
                        text = if (downloadedCount == 0) "None yet"
                        else "$downloadedCount title(s) · about ${downloadedCount * 350} MB",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Button(
                    onClick = onClearDownloads,
                    enabled = downloadedCount > 0
                ) { Text("Clear") }
            }
        }

        item { SectionHeader("User profile") }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = settings.profileName.take(1).uppercase().ifBlank { "?" },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(Modifier.size(16.dp))
                OutlinedTextField(
                    value = settings.profileName,
                    onValueChange = { onSettingsChange(settings.copy(profileName = it)) },
                    label = { Text("Display name") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item { SectionHeader("System info") }
        item { InfoRow("App version", "1.0.0") }
        item { InfoRow("Package", "com.ahemon.streamui") }
        item { InfoRow("License", "Open source · MIT") }
        item { Spacer(Modifier.height(24.dp)) }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Column {
        Spacer(Modifier.height(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(4.dp))
        HorizontalDivider()
    }
}

@Composable
private fun SwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun ChoiceRow(
    title: String,
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            options.forEach { option ->
                FilterChip(
                    selected = option == selected,
                    onClick = { onSelect(option) },
                    label = { Text(option) }
                )
            }
        }
    }
}

@Composable
private fun InfoRow(title: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            title,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.weight(1f)
        )
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
