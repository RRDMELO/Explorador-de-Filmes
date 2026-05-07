# 🎬 Explorador de Filmes

[![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/) [![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose) [![Android](https://img.shields.io/badge/Android-minSdk%2024-3DDC84?logo=android&logoColor=white)](https://developer.android.com/) [![Gradle](https://img.shields.io/badge/Gradle-02303A?logo=gradle&logoColor=white)](https://gradle.org/) [![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Um aplicativo Android desenvolvido em **Kotlin com Jetpack Compose** que permite explorar, buscar e favoritar filmes usando a API do **The Movie Database (TMDB)**.

Este é um projeto desafio da **RocketSeat** que demonstra boas práticas de desenvolvimento Android moderno.

---

## 📋 Características

✨ **Funcionalidades Principais:**
- 🎥 **Explorar Filmes Populares** - Visualize filmes populares em um grid de 2 colunas
- 🔍 **Buscar Filmes** - Pesquise por título de filme em tempo real
- ❤️ **Marcar Favoritos** - Salve seus filmes favoritos localmente
- 📱 **Detalhes do Filme** - Veja informações completas sobre cada filme
- 📊 **Rating em Tempo Real** - Visualize ratings reais da API TMDB
- 🎨 **Design Moderno** - Interface limpa com overlay de gradiente
- ♻️ **Scroll Infinito** - Carregue mais filmes automaticamente ao fazer scroll

---

## 🏗️ Arquitetura

O projeto utiliza **MVVM Pattern** com separação de responsabilidades:

```
app/src/main/java/dev/RRM/desafioexploradordefilmes/
├── data/
│   ├── api/                  # Configuração Retrofit + API TMDB
│   ├── model/                # Data classes (Movie, etc)
│   └── repository/           # MovieRepository
├── ui/
│   ├── main/                 # Telas principais
│   │   ├── MainActivity.kt
│   │   ├── MovieScreen.kt
│   │   ├── MovieGridCard.kt  # Card com overlay
│   │   ├── MovieList.kt      # Grid LazyVerticalGrid
│   │   ├── SearchScreen.kt
│   │   ├── FavoritesScreen.kt
│   │   └── MoviesViewModel.kt
│   ├── details/              # Tela de detalhes
│   └── theme/                # Cores, tipografia, tema
└── utils/                    # Formatadores
```

---

## 🛠️ Tecnologias

- **Kotlin** - Linguagem de programação
- **Jetpack Compose** - UI Framework moderno
- **ViewModel** - Gerenciamento de estado
- **StateFlow** - Reactive programming
- **Retrofit + Gson** - Requisições HTTP e serialização JSON
- **Coil** - Carregamento de imagens
- **Kotlin Coroutines** - Programação assíncrona
- **Navigation Compose** - Navegação entre telas

---

## 🎨 Design

---

## 📸 Screenshots

| Tela inicial | Busca | Busca (resultado) | Favoritos |
|---|---|---|---|
| ![Tela inicial](img/Tela.jpg) | ![Busca](img/Busca.jpg) | ![Busca finalizada](img/BuscaFinalizada.jpg) | ![Favoritos](img/Favoritos.jpg) |


## 🚀 Como Executar

### Pré-requisitos
- Android Studio (última versão)
- JDK 11+
- SDK Android 24+

### Passos

1. **Clone o repositório**
```bash
git clone https://github.com/seu-usuario/Explorador-de-Filmes.git
cd Explorador-de-Filmes
```

2. **Configure a API Key**
   - Acesse [The Movie Database (TMDB)](https://www.themoviedb.org/settings/api)
   - Obtenha sua API Key
   - Abra `local.properties` e adicione:
   ```properties
   API_KEY=sua_api_key_aqui
   ```

3. **Compile e execute**
```bash
./gradlew assembleDebug
```

4. **Instale no emulador ou dispositivo**
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 📱 Navegação

- **Aba Populares** → Lista de filmes populares (grid 2 colunas)
- **Aba Buscar** → Pesquise filmes por título (com teclado automático)
- **Aba Favoritos** → Visualize seus filmes favoritos salvos

---

## 🔄 Fluxo de Dados

```
API TMDB
   ↓
MovieRepository
   ↓
MoviesViewModel (StateFlow)
   ↓
Screen (Composable)
   ↓
Cards (MovieGridCard)
```

---

## 📦 Dependências Principais

```gradle
// Compose
androidx.compose.ui:ui
androidx.compose.material3:material3
androidx.compose.navigation:navigation

// Networking
com.squareup.retrofit2:retrofit
com.squareup.okhttp3:okhttp
com.google.code.gson:gson

// Image Loading
io.coil-kt:coil-compose

// Coroutines
org.jetbrains.kotlinx:kotlinx-coroutines-core
org.jetbrains.kotlinx:kotlinx-coroutines-android
```

---

## 🎓 Aprendizados

Este projeto demonstra:
- ✅ MVVM Architecture Pattern
- ✅ Jetpack Compose UI Framework
- ✅ StateFlow para reactive state management
- ✅ Retrofit para API integration
- ✅ Kotlin Coroutines para operações assíncronas
- ✅ Navigation Compose para roteamento
- ✅ LazyVerticalGrid para listas eficientes
- ✅ Overlay gradients e design moderno

---

## 🎯 Desafio RocketSeat

Desenvolvido como parte do desafio da **RocketSeat** com os seguintes requisitos:
- ✅ Explorar filmes populares
- ✅ Buscar filmes por título
- ✅ Sistema de favoritos
- ✅ Tela de detalhes
- ✅ Integração com API TMDB
- ✅ UI responsiva com Compose
- ✅ Padronização de código

---

## 📄 Licença

Este projeto está sob a licença **MIT**. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

## 👨‍💻 Autor

Desenvolvido por **RRM** como desafio da RocketSeat.

---

## 🤝 Contribuições

Contribuições são bem-vindas! Faça um fork do projeto, crie uma branch para sua feature e envie um pull request.


