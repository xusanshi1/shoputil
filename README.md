# ShopUtil

An Android shopping utility app built with Jetpack Compose.

## Project Structure

The project follows a standard Android project structure with Jetpack Compose:

```
shoputil/
├── app/                 # Main application module
├── gradle/              # Gradle wrapper and configuration
├── build.gradle.kts     # Top-level build configuration
├── gradle.properties    # Gradle properties
├── gradlew              # Gradle wrapper script
├── settings.gradle.kts  # Project settings and module declarations
└── README.md           # This file
```

For detailed project structure, see [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md).

## Features

- Modern UI with Jetpack Compose
- Shopping utilities and tools
- Material Design 3
- Dark theme support
- Dynamic color support (Android 12+)
- User authentication flow (Login/Logout)
- Splash screen with countdown
- Home screen with navigation

## Getting Started

1. Clone the repository
2. Open in Android Studio
3. Wait for Gradle sync to complete
4. Build and run the project

## Requirements

- Android Studio Jellyfish or later
- Kotlin 1.8+
- Android SDK 35
- JDK 17+

## Building the Project

### From Android Studio

1. Open the project in Android Studio
2. Wait for Gradle to sync dependencies
3. Select 'Run > Run app' or click the Run button

### From Command Line

```bash
# Make gradlew executable (Unix/Linux/macOS)
chmod +x gradlew

# Build the project
./gradlew build

# Run tests
./gradlew test

# Assemble debug APK
./gradlew assembleDebug
```

## Architecture

The app follows MVVM architecture pattern with:

- **View**: Jetpack Compose UI components ([LoginScreen](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/ui/LoginScreen.kt), [HomeScreen](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/ui/HomeScreen.kt))
- **ViewModel**: Android ViewModel for UI-related data ([LoginViewModel](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/viewmodel/LoginViewModel.kt))
- **Repository**: Data layer abstraction ([AuthRepository](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/repository/AuthRepository.kt))
- **Data Source**: Local test user data

## Dependencies

Key dependencies include:

- Jetpack Compose (UI toolkit)
- Material Design 3
- AndroidX Lifecycle
- Kotlin Coroutines
- Koin (Dependency Injection)

For a complete list of dependencies, see [app/build.gradle.kts](app/build.gradle.kts).

## License

This project is licensed under the MIT License.
