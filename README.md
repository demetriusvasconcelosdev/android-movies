# Explorador de filmes

Search TMDB movies and open a synopsis and rating for each result.

## Run locally

Open this directory in Android Studio with JDK 17, Gradle 8.11.1 and Android SDK 35. Sync the project and run the app module on API 26 or later.

Supply a TMDB read token at runtime. Leave the title blank for popular movies. This single-module prototype is not endorsed by TMDB.

## Project structure

The Android activity owns the screen and events. MovieCatalog lives in the data package and isolates remote data access.

## Verification

Compile the app module with SDK 35 and exercise the screen on a device or emulator.

<!-- fluxo -->
## Fluxo da aplicação

Informe um token de leitura do TMDB e o título para pesquisar. Ao tocar em um resultado, o aplicativo apresenta sinopse e nota. As capturas vão até o preenchimento do título. A consulta externa exige um token válido.

_Capturas da Activity com Robolectric em modo gráfico nativo, API 34._

| Campos da pesquisa | Título preenchido antes da consulta |
| --- | --- |
| <img src="docs/fluxo/1.png" width="310" alt="Campos da pesquisa"> | <img src="docs/fluxo/2.png" width="310" alt="Título preenchido antes da consulta"> |
<!-- /fluxo -->
