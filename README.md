# DealZone

An Android e-commerce sample app built with Kotlin and Jetpack Compose. Products come from the [Fake Store API](https://fakestoreapi.com).

## Features

- Product list with images and prices
- Search by name (case-insensitive) and filter by category
- Empty state with a "Clear filters" button
- Product detail screen
- Loading and error states with Retry
- Profile and settings screen

## Tech Stack

- Kotlin, Jetpack Compose (Material 3)
- MVVM with StateFlow
- Navigation Component with Fragments
- Hilt
- Retrofit, Gson, OkHttp, Coroutines
- Coil

## Project Structure

```
com.treinetic.dealzone
├── core          constants, network models, theme, utils
├── data          API interface and repository
├── di            Hilt network module
├── model         app data classes
└── ui
    ├── activity    MainActivity
    ├── components  reusable composables
    └── fragments   productlist, productdetail, profile
```

## Getting Started

Requirements: Android Studio, Android SDK 36, a device or emulator with Android 8.0 (API 26) or later, and an internet connection.

```
git clone https://github.com/reshika2002/DecemberEval.git
```

Open the folder in Android Studio, wait for the Gradle sync, then run the `app` configuration.

To build from a terminal:

```
./gradlew assembleDebug
```

## Branches

| Branch | Contents |
|--------|----------|
| `task1` | Reusable components and navigation, search and filter |
| `task3` | REST API with loading and error states |
| `task5` | Profile and settings screen |

The profile screen uses sample data, and Log out is a demo action.
