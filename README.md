# StreamUI

A minimalist open-source video streaming app UI in **Kotlin + Jetpack Compose**
(Material 3, dynamic system colors).

> UI scaffold: navigation, screens, and settings are complete and interactive.
> The catalog is sample data (public-domain / open-license titles plus invented
> sample anime entries) and the player is the next step.

## Screens

- **Home** — featured header, "Popular movies" and "Trending anime" rows,
  clean rounded movie cards with save-to-list.
- **Search** — search bar plus mood-based genre categories
  (Feel-good, Thrilling, Cozy, Dark, Adventurous, Romantic, Funny, Classic).
- **Your Stuff** — saved titles and downloads, with an empty state that
  encourages saving or downloading something.
- **Settings** — sectioned menu:
  - *App settings* — theme (System/Light/Dark), use system colors
  - *Watching preferences* — subtitle size & style with live preview,
    playback speed, autoplay next, skip intro
  - *Getting videos* — download quality, Wi-Fi-only downloads, storage
  - *User profile* — display name and avatar initial
  - *System info* — version, package, license
- **Detail sheet** — tap any card for synopsis, Play, Save, Download.

The theme follows the system (Material You dynamic color on Android 12+,
built-in palette otherwise) with smooth rounded cards throughout.

## Project structure

```
app/src/main/java/com/ahemon/streamui/
├── MainActivity.kt          # entry point
├── App.kt                   # shell: header, bottom nav, state
├── data/
│   ├── Models.kt            # Movie model, moods
│   ├── SampleData.kt        # sample catalog (replace with your own)
│   └── AppSettings.kt       # settings state
└── ui/
    ├── theme/Theme.kt       # Material 3 + dynamic color
    ├── components/MovieCard.kt
    └── screens/
        ├── HomeScreen.kt
        ├── SearchScreen.kt
        ├── YourStuffScreen.kt
        ├── SettingsScreen.kt
        └── DetailSheet.kt
```

## Build

- **Android Studio:** open the project folder and run the `app` configuration.
  (Studio generates the Gradle wrapper on first import.)
- **GitHub Actions:** every push to `main` builds a debug APK —
  download it from the workflow run's artifacts.

Requirements: JDK 17, Android SDK 35. Min SDK 24, target SDK 35.

## Make it yours

- Rename the app: `app_name` in `res/values/strings.xml`, and the package
  `com.ahemon.streamui` if you want your own ID.
- Replace `data/SampleData.kt` with your own legal catalog.
- Next steps: Media3/ExoPlayer playback, DataStore persistence for settings
  and lists, real poster artwork.

## License

MIT
