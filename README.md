# MoviesCompose 🎬

MoviesCompose is a modern Android application for exploring popular movies and TV shows using [The Movie Database (TMDB)](https://www.themoviedb.org/) API. This app is built with **Jetpack Compose** following **Clean Architecture** principles.

## 🛠️ Tech Stack
- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Architecture:** Clean Architecture (Domain, Data, UI Layers)
- **Dependency Injection:** [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Networking:** [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/)
- **Serialization:** [Moshi](https://github.com/square/moshi)
- **Image Loading:** [Coil](https://coil-kt.github.io/coil/)
- **Reactive Programming:** [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html)
- **Local Storage:** [Room Database](https://developer.android.com/training/data-storage/room)
- **Navigation:** [Compose Navigation](https://developer.android.com/jetpack/compose/navigation)

## 🏗️ Project Structure
The project is organized into layers to ensure scalability and testability:
- **`data`**: Contains repository implementations, data sources (API & Local DB), and DTOs (Data Transfer Objects).
- **`domain`**: Contains business logic, repository abstractions (Interfaces), and Use Cases.
- **`ui`**: Contains UI components (Composables), ViewModels, and state management logic.
- **`di`**: Contains Hilt modules for dependency injection.
- **`utils`**: Contains helper classes and constants.

## 🚀 Getting Started
1. Clone this repository.
2. Obtain an API Key from [TMDB](https://www.themoviedb.org/documentation/api).
3. Add your API Key to the `local.properties` file:
   ```properties
   TMDB_BASE_URL=https://api.themoviedb.org/3/
   TMDB_API_KEY=YOUR_API_KEY_HERE
   TMDB_IMAGE_URL=https://image.tmdb.org/t/p/w500
   ```
4. Build and run the app using Android Studio.

## 📄 License
This project is for educational purposes. Feel free to use and modify it as needed.
