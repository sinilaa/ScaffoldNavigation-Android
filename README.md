# Scaffold and Navigation

## Description

This is a simple Android application that demonstrates navigation between multiple screens using Jetpack Compose and Material 3.

The application consists of three screens: Home, Info, and Settings. The Home screen contains a TopAppBar with a dropdown menu that allows the user to navigate to the Info and Settings screens.

The Info and Settings screens have their own TopAppBar with a back button that allows the user to return to the previous screen.

## Navigation

The application uses Navigation Compose to handle navigation between screens.

The application contains three routes:

- **Home:** The main screen of the application.
- **Info:** Displays the Info screen.
- **Settings:** Displays the Settings screen.

The user can navigate between screens using the dropdown menu in the Home screen's TopAppBar. The back arrow on the Info and Settings screens allows the user to navigate back.

## Components

The application uses two reusable TopAppBar components:

- **MainTopAppBar:** Displays the application title, a menu icon, and a dropdown menu with navigation options.
- **ScreenTopBar:** Displays the screen title and a back arrow icon.

Each screen is implemented using Scaffold.

## Technologies used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Navigation Compose

## Running the application

1. Clone the repository.
2. Open the project in Android Studio.
3. Wait for Gradle to sync the project.
4. Connect an Android phone with USB debugging enabled, or start an Android emulator.
5. Click the Run button in Android Studio to launch the application.
