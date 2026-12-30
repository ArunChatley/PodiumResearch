# PodiumResearch

PodiumResearch is a legacy Android app (Java) for research surveys, built as a portfolio project. The codebase includes login and sign-up screens, a survey-questions flow with a finish screen, earnings and history screens, notifications, and profile editing.

## Features (from the code)

- Splash, login, and sign-up screens
- Survey questions and finish-survey screens
- Earnings and history screens
- Notifications and edit-profile screens
- Bottom-navigation home

## Tech stack

- Java, Android SDK (compile/target SDK 29, min SDK 16)
- Gradle with AndroidX (AppCompat, Material, RecyclerView, CardView, ConstraintLayout)
- Retrofit 2 with Gson converter, OkHttp logging interceptor
- Glide and Picasso for image loading, CircleIndicator
- Package: `com.podiumresearch`

## Project structure

```text
app/                    Android application module
  src/main/java/        Java source (activities, adapters, models)
  src/main/res/         Layouts, drawables, and other resources
build.gradle            Top-level build configuration
settings.gradle         Module settings
gradlew / gradlew.bat   Gradle wrapper
```

## Getting started

1. Clone this repository.
2. Open the project in Android Studio.
3. Let Gradle sync and download dependencies (an older Gradle/Android plugin version is used, so a compatible JDK/Android Studio setup may be needed).
4. Run the `app` configuration on an emulator or device.

> Note: This is a legacy/portfolio project from the 2018-2021 era. Backend services referenced in the code may no longer be available, and the project is shared for reference rather than active production use.

## Author

Arun Kumar
