package com.ahemon.streamui.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

/** How the app picks light vs dark. */
enum class ThemeMode { SYSTEM, LIGHT, DARK }

private val BrandLight = lightColorScheme(
    primary = Color(0xFF5B5BD6),
    secondary = Color(0xFF0E7C86),
    tertiary = Color(0xFFB15C9E)
)

private val BrandDark = darkColorScheme(
    primary = Color(0xFFB9B9FF),
    secondary = Color(0xFF7FD4DE),
    tertiary = Color(0xFFFFB1DC)
)

/**
 * Material 3 theme. When [useSystemColors] is on (default) the palette comes
 * from the device wallpaper (dynamic color, Android 12+), so the app matches
 * the system. Otherwise a built-in brand palette is used.
 */
@Composable
fun StreamUITheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    useSystemColors: Boolean = true,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val context = LocalContext.current
    val colorScheme = when {
        useSystemColors && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        darkTheme -> BrandDark
        else -> BrandLight
    }
    MaterialTheme(colorScheme = colorScheme, content = content)
}
