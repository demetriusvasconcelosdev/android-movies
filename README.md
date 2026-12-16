# Explorador de filmes

Search TMDB movies and open a synopsis and rating for each result.

## Run locally

Open this directory in Android Studio with JDK 17, Gradle 8.11.1 and Android SDK 35. Sync the project and run the app module on API 26 or later.

Supply a TMDB read token at runtime. Leave the title blank for popular movies. This single-module prototype is not endorsed by TMDB.

## Project structure

The Android activity owns the screen and events. MovieCatalog lives in the data package and isolates remote data access.

## Verification

Compile the app module with SDK 35 and exercise the screen on a device or emulator.
