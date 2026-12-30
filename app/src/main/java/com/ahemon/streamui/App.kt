package com.ahemon.streamui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.ahemon.streamui.data.AppSettings
import com.ahemon.streamui.data.Movie
import com.ahemon.streamui.data.SampleData
import com.ahemon.streamui.data.Section
import com.ahemon.streamui.ui.screens.DetailSheet
import com.ahemon.streamui.ui.screens.HomeScreen
import com.ahemon.streamui.ui.screens.SearchScreen
import com.ahemon.streamui.ui.screens.SettingsScreen
import com.ahemon.streamui.ui.screens.YourStuffScreen
import com.ahemon.streamui.ui.theme.StreamUITheme
import com.ahemon.streamui.ui.theme.ThemeMode
import kotlinx.coroutines.launch

private enum class Tab { HOME, SEARCH, YOUR_STUFF, SETTINGS }

/**
 * App shell: minimalist header, three-tab bottom navigation
 * (Home / Search / Your Stuff), Settings from the header icon.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamApp() {
    var settings by remember { mutableStateOf(AppSettings()) }
    var themeModeName by rememberSaveable { mutableStateOf(ThemeMode.SYSTEM.name) }
    var useSystemColors by rememberSaveable { mutableStateOf(true) }
    val themeMode = ThemeMode.valueOf(themeModeName)

    var tab by rememberSaveable { mutableStateOf(Tab.HOME) }
    var savedIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var downloadedIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var selected by remember { mutableStateOf<Movie?>(null) }

    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun toggleSave(movie: Movie) {
        savedIds = if (movie.id in savedIds) savedIds - movie.id else savedIds + movie.id
    }

    StreamUITheme(themeMode = themeMode, useSystemColors = useSystemColors) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (tab) {
                                Tab.HOME -> "StreamUI"
                                Tab.SEARCH -> "Search"
                                Tab.YOUR_STUFF -> "Your Stuff"
                                Tab.SETTINGS -> "Settings"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    navigationIcon = {
                        if (tab == Tab.SETTINGS) {
                            IconButton(onClick = { tab = Tab.HOME }) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                            }
                        }
                    },
                    actions = {
                        if (tab != Tab.SETTINGS) {
                            IconButton(onClick = { tab = Tab.SETTINGS }) {
                                Icon(Icons.Filled.Settings, contentDescription = "Settings")
                            }
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = tab == Tab.HOME,
                        onClick = { tab = Tab.HOME },
                        icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = tab == Tab.SEARCH,
                        onClick = { tab = Tab.SEARCH },
                        icon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
                        label = { Text("Search") }
                    )
                    NavigationBarItem(
                        selected = tab == Tab.YOUR_STUFF,
                        onClick = { tab = Tab.YOUR_STUFF },
                        icon = { Icon(Icons.Filled.Bookmark, contentDescription = "Your Stuff") },
                        label = { Text("Your Stuff") }
                    )
                }
            },
            snackbarHost = { SnackbarHost(snackbar) }
        ) { padding ->
            val modifier = Modifier.padding(padding)
            when (tab) {
                Tab.HOME -> HomeScreen(
                    featured = SampleData.featured,
                    popular = SampleData.bySection(Section.POPULAR),
                    anime = SampleData.bySection(Section.ANIME),
                    savedIds = savedIds,
                    onToggleSave = ::toggleSave,
                    onOpen = { selected = it },
                    modifier = modifier
                )
                Tab.SEARCH -> SearchScreen(
                    catalog = SampleData.catalog,
                    savedIds = savedIds,
                    onToggleSave = ::toggleSave,
                    onOpen = { selected = it },
                    modifier = modifier
                )
                Tab.YOUR_STUFF -> YourStuffScreen(
                    saved = SampleData.catalog.filter { it.id in savedIds },
                    downloaded = SampleData.catalog.filter { it.id in downloadedIds },
                    onRemoveSaved = { savedIds = savedIds - it.id },
                    onRemoveDownload = { downloadedIds = downloadedIds - it.id },
                    onOpen = { selected = it },
                    onBrowse = { tab = Tab.HOME },
                    modifier = modifier
                )
                Tab.SETTINGS -> SettingsScreen(
                    settings = settings.copy(
                        themeMode = themeMode,
                        useSystemColors = useSystemColors
                    ),
                    onSettingsChange = { updated ->
                        settings = updated
                        themeModeName = updated.themeMode.name
                        useSystemColors = updated.useSystemColors
                    },
                    downloadedCount = downloadedIds.size,
                    onClearDownloads = { downloadedIds = emptySet() },
                    modifier = modifier
                )
            }
        }

        selected?.let { movie ->
            DetailSheet(
                movie = movie,
                isSaved = movie.id in savedIds,
                isDownloaded = movie.id in downloadedIds,
                onToggleSave = { toggleSave(movie) },
                onDownload = {
                    downloadedIds = downloadedIds + movie.id
                    scope.launch { snackbar.showSnackbar("Added to downloads") }
                },
                onPlay = {
                    scope.launch {
                        snackbar.showSnackbar("Player arrives in the next step")
                    }
                },
                onDismiss = { selected = null }
            )
        }
    }
}
