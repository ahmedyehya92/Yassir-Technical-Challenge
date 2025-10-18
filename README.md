# Rick and Morty Characters App

A modern Android application built with Kotlin and Jetpack Compose that displays characters from the Rick and Morty API with pagination and search functionality.

## 📱 Features

### Screen 1: Character List
- ✅ Displays a paginated list of Rick and Morty characters (20 characters per page)
- ✅ Each list item shows:
  - Character name
  - Character image
  - Species
  - Status with color indicator (Alive/Dead/Unknown)
- ✅ Search functionality to filter characters by name
- ✅ Pull-to-refresh support
- ✅ Error handling with retry mechanism
- ✅ Empty state handling
- ✅ Beautiful Material Design 3 UI with animations

### Screen 2: Character Details
- ✅ Detailed view showing:
  - Character name
  - Large character image with gradient overlay
  - Species
  - Status with color indicator
  - Character ID
- ✅ Back navigation
- ✅ Error handling

## 🏗️ Architecture

The app follows **Clean Architecture** principles with three distinct layers:

### Presentation Layer (`app` module)
- **UI**: Jetpack Compose screens following Material Design 3
- **ViewModels**: MVI (Model-View-Intent) pattern using BaseViewModel
- **Navigation**: Jetpack Navigation Compose
- **State Management**: StateFlow and Compose State
- **Dependency Injection**: Hilt

### Domain Layer (`domain` module)
- **Use Cases**: Business logic encapsulation
  - `GetCharactersUseCase`: Fetch paginated characters
  - `SearchCharactersUseCase`: Search characters by name
  - `GetCharacterDetailsUseCase`: Fetch character details
- **Models**: Domain entities
- **Repository Interfaces**: Define data operations contracts

### Data Layer (`data` module)
- **Repositories**: Implementation of domain repository interfaces
- **Data Sources**:
  - Remote: Retrofit API service
  - Paging: Android Paging 3 for efficient pagination
- **Network**: OkHttp, Retrofit, Gson
- **Error Handling**: Centralized error handler
- **Dependency Injection**: Hilt modules

## 🛠️ Technologies & Libraries

### Core
- **Kotlin**: 2.0.21
- **Min SDK**: 24
- **Target SDK**: 36
- **Gradle**: 8.13.0

### UI
- **Jetpack Compose**: Modern declarative UI
- **Material Design 3**: Latest Material Design components
- **Glide Compose**: Image loading and caching

### Architecture Components
- **Jetpack Navigation Compose**: Type-safe navigation
- **Lifecycle**: ViewModel, LiveData, StateFlow
- **Paging 3**: Efficient pagination with Compose support

### Networking
- **Retrofit**: 2.11.0 - REST API client
- **OkHttp**: 4.11.0 - HTTP client with logging
- **Gson**: 2.10.1 - JSON parsing
- **Coroutines**: Asynchronous programming

### Dependency Injection
- **Hilt**: 2.51.1 - Dependency injection framework

### Testing
- **JUnit**: 4.13.2
- **Espresso**: UI testing
- **MockK**: Mocking framework (ready for unit tests)

## 📂 Project Structure

```
YassirTechnicalChallenge/
├── app/                                    # Presentation Layer
│   ├── src/main/java/.../
│   │   ├── MainActivity.kt                # Entry point
│   │   ├── YassirApplication.kt          # Application class with Hilt
│   │   └── ui/
│   │       ├── base/                     # Base classes
│   │       │   └── BaseViewModel.kt      # MVI base ViewModel
│   │       ├── features/
│   │       │   ├── characters_list/      # Characters List Feature
│   │       │   │   ├── CharactersContract.kt
│   │       │   │   ├── CharactersViewModel.kt
│   │       │   │   └── CharactersScreen.kt
│   │       │   └── character_details/    # Character Details Feature
│   │       │       ├── CharacterDetailsContract.kt
│   │       │       ├── CharacterDetailsViewModel.kt
│   │       │       └── CharacterDetailsScreen.kt
│   │       ├── navigation/               # Navigation setup
│   │       │   ├── NavigationRoutes.kt
│   │       │   └── AppNavGraph.kt
│   │       └── theme/                    # Material Design 3 theme
│   └── build.gradle.kts
├── domain/                                # Domain Layer
│   ├── src/main/java/.../
│   │   ├── base/                        # Base classes
│   │   │   ├── UseCaseResult.kt
│   │   │   └── IValidationError.kt
│   │   └── features/
│   │       ├── characters_list/
│   │       │   ├── GetCharactersUseCase.kt
│   │       │   └── SearchCharactersUseCase.kt
│   │       └── character_details/
│   │           └── GetCharacterDetailsUseCase.kt
│   └── build.gradle.kts
├── data/                                  # Data Layer
│   ├── src/main/java/.../
│   │   ├── base/                        # Base classes
│   │   │   ├── BaseDataSource.kt
│   │   │   ├── Resource.kt
│   │   │   └── ErrorHandler.kt
│   │   ├── di/                          # Dependency Injection
│   │   │   ├── RetrofitModule.kt
│   │   │   ├── RepositoryModule.kt
│   │   │   └── DataSourceModule.kt
│   │   ├── features/
│   │   │   └── characters_list/
│   │   │       ├── datasource/
│   │   │       │   ├── remote/          # API service
│   │   │       │   └── paging/          # Paging source
│   │   │       ├── repository/          # Repository implementation
│   │   │       ├── remote_models/       # Network DTOs
│   │   │       └── ui_models/           # Domain models
│   │   └── network/                     # Network error handling
│   └── build.gradle.kts
├── gradle/
│   └── libs.versions.toml               # Version catalog
└── README.md
```

## 🚀 Building and Running

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or later
- Android SDK 36
- Internet connection (for API calls)

### Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd YassirTechnicalChallenge
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory

3. **Sync Gradle**
   - Android Studio should automatically sync Gradle
   - If not, click "Sync Project with Gradle Files"

4. **Build the project**
   ```bash
   ./gradlew assembleDebug
   ```

5. **Run the app**
   - Connect an Android device or start an emulator
   - Click "Run" in Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

## 🎨 Design Decisions

### 1. Clean Architecture
- **Why**: Separation of concerns, testability, maintainability, and scalability
- **Benefit**: Each layer has a single responsibility and can be tested independently

### 2. MVI (Model-View-Intent) Pattern
- **Why**: Unidirectional data flow makes state management predictable
- **Benefit**: Easier debugging, time-travel debugging capability, and better state consistency

### 3. Jetpack Compose
- **Why**: Modern declarative UI, less boilerplate, better performance
- **Benefit**: Faster development, reactive UI updates, and native Material Design 3 support

### 4. Paging 3 Library
- **Why**: Efficient memory usage for large datasets
- **Benefit**: Automatic loading, caching, and error handling

### 5. Hilt for Dependency Injection
- **Why**: Official Android DI solution, less boilerplate than Dagger 2
- **Benefit**: Compile-time safety, easier setup, and Android lifecycle aware

### 6. Repository Pattern with Caching
- **Why**: Single source of truth, offline support capability
- **Benefit**: Better performance and reduced API calls

### 7. Sealed Classes for State
- **Why**: Type-safe state management
- **Benefit**: Compiler-enforced exhaustive when statements

### 8. Kotlin Coroutines & Flow
- **Why**: Modern asynchronous programming for Android
- **Benefit**: Cleaner code, better lifecycle management, and cancellation support

## 🧪 Testing

The project structure supports comprehensive testing:

### Unit Tests (Planned/Ready)
- **Domain Layer**: Use case testing with MockK
- **ViewModel Tests**: State and event handling
- **Repository Tests**: Data operations

### UI Tests (Planned/Ready)
- **Compose UI Tests**: Screen interactions
- **Navigation Tests**: Flow testing

To run tests:
```bash
./gradlew test                    # Unit tests
./gradlew connectedAndroidTest    # Instrumentation tests
```

## 📝 API Reference

The app uses the [Rick and Morty API](https://rickandmortyapi.com/):

- **Base URL**: `https://rickandmortyapi.com/api/`
- **Endpoints Used**:
  - `GET /character?page={page}` - Get paginated characters
  - `GET /character/{id}` - Get character by ID
  - `GET /character?page={page}&name={query}` - Search characters

## 🔮 Future Enhancements

1. **Offline Support**: Room database for caching
2. **Favorites**: Save favorite characters locally
3. **Filters**: Filter by status, species, gender
4. **Dark Theme**: Proper dark mode support
5. **Unit Tests**: Comprehensive test coverage
6. **UI Tests**: End-to-end testing
7. **Performance**: Image placeholder, shimmer effects
8. **Accessibility**: TalkBack support, content descriptions
9. **Analytics**: Track user interactions
10. **Error Recovery**: Better error messages and retry strategies

## 📄 License

This project is for technical assessment purposes.

## 👨‍💻 Author

Ahmed Yehya

## 🙏 Acknowledgments

- [Rick and Morty API](https://rickandmortyapi.com/) for the free API
- Android team for Jetpack Compose and modern Android development tools
- Material Design team for the design system


