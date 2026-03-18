# Doctor App UI

A beginner-friendly Android app built with **Kotlin**, **Jetpack Compose**, and **Material 3**.

## Screen Flow

- `SplashScreen` opens first
- After a short delay, it moves to `HomeScreen`
- Tapping the forward arrow on a doctor card opens `DoctorDetailScreen`
- Pressing back on detail returns to `HomeScreen`
- The theme icon on the home screen toggles light and dark mode

## Key Files

- `app/src/main/java/com/example/hrms/MainActivity.kt`
  - App entry point
  - Hosts the app theme and navigation container

- `app/src/main/java/com/example/hrms/navigation/Routes.kt`
  - Central route definitions
  - Converts saved route values back into screen models

- `app/src/main/java/com/example/hrms/navigation/AppNavHost.kt`
  - Manages `Splash -> Home -> Doctor Detail`
  - Adds animated transitions between screens
  - Handles back navigation from detail screen

- `app/src/main/java/com/example/hrms/ui/screens/SplashScreen.kt`
  - Intro screen with doctor image and app title

- `app/src/main/java/com/example/hrms/ui/screens/HomeScreen.kt`
  - Main doctor app screen
  - Includes theme toggle and doctor cards

- `app/src/main/java/com/example/hrms/ui/screens/DoctorDetailScreen.kt`
  - Doctor profile detail UI
  - Includes a hero-style image entrance animation

- `app/src/main/java/com/example/hrms/ui/theme/ThemeState.kt`
  - Stores light/dark mode state

## Run

Open the project in Android Studio and run the `app` configuration.

Optional Gradle command:

```bash
./gradlew assembleDebug
```

## Notes

- The project uses reusable Compose components and previews.
- Navigation is intentionally simple and beginner-friendly.
- Route state and theme state are preserved across simple activity recreation.

