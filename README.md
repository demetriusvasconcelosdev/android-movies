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

Digite Cinema e toque em **Pesquisar**. Abra Cinema na Praça para consultar a sinopse e a nota de 8,2. Ao fechar a janela, a lista continua disponível para selecionar outro título.

_As capturas mostram a Activity em execução local com Robolectric, API 34. O teste forneceu uma resposta HTTP simulada com filmes fictícios. Para consultar o catálogo real, informe um token de leitura do TMDB._

| Formulário de pesquisa | Resultados para Cinema |
| --- | --- |
| <img src="docs/fluxo/1.png" width="310" alt="Formulário de pesquisa"> | <img src="docs/fluxo/2.png" width="310" alt="Resultados para Cinema"> |

**Detalhes do filme selecionado**

<img src="docs/fluxo/3.png" width="440" alt="Diálogo com título, sinopse, avaliação e ação de fechar">
<!-- /fluxo -->
