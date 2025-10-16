# BreedsMVVMArchitectureProjectApp
- BreedsMVVMArchitectureProjectApp

## Main ScreenShot

<img width="470" height="1001" alt="image" src="https://github.com/user-attachments/assets/00c0bffe-8b3e-4bae-8bd4-2998aded8bd5" />

---

## 🐶 Breeds MVVM Architecture Project (Jetpack Compose + Retrofit)

- This Android application demonstrates how to build a **clean and modern MVVM architecture** using **Jetpack Compose**, **Retrofit**, **Coroutines**, and **StateFlow**.
- The app fetches a list of dog breeds and their sub-breeds from the **Dog CEO API** — [https://dog.ceo/api/breeds/list/all](https://dog.ceo/api/breeds/list/all) — and displays them in a modern Compose UI.

---

## 🚀 Overview

**Main Screen Displayed:** **`MainMessageList()`**  
The app connects to a public REST API, retrieves JSON data, and displays it using reactive UI components.  
It demonstrates:
- Clean separation between **UI, ViewModel, Repository, and Network layers**.
- State management using **Kotlin Flow** and **sealed classes**.
- Asynchronous operations using **Kotlin Coroutines**.
- Declarative UI with **Jetpack Compose**.

---

## 🏗️ Architecture
- The project follows the **MVVM (Model-View-ViewModel)** pattern with a **Repository layer** for data abstraction:

```
UI (Jetpack Compose)
↓
ViewModel (StateFlow + Coroutines)
↓
Repository (Data abstraction layer)
↓
Retrofit API (Network layer)
```

Each layer has a clear responsibility:
- **UI Layer (Compose):** Displays data and reacts to **`UiState`** changes (Loading, Success, Error).
- **ViewModel Layer:** Handles business logic and exposes reactive data using **`StateFlow`**.
- **Repository Layer:** Interacts with Retrofit to fetch data and return results to ViewModel.
- **Network Layer:** Defines endpoints and parses JSON responses using Retrofit + Gson.

---

## ✨ Features

- ✅ Fetches real-time breed data from [Dog CEO API](https://dog.ceo/api).
- ✅ Implements **MVVM architecture** with clean separation of concerns.
- ✅ Uses **Jetpack Compose** for declarative, reactive UI design.
- ✅ Integrates **Retrofit** for RESTful API calls.
- ✅ Handles **loading, success, and error** states gracefully.
- ✅ Uses **Kotlin Coroutines + Flow** for asynchronous, lifecycle-safe operations.
- ✅ Simple and extensible for adding pagination, caching, or search.

---

## 🧱 Key Components

| Layer | Component | Description |
|-------|------------|-------------|
| **UI** | **`MessageScreen`**, **`MainMessageList`** | Displays breeds list and handles loading/error states using Compose. |
| **ViewModel** | **`MessageViewModel`** | Handles data fetching, business logic, and exposes **`UiState`** via **`StateFlow`**. |
| **Repository** | **`MessageRepository`** | Provides a clean API for fetching data from the network. |
| **Network** | **`RetrofitAPI`**, **`RetrofitHelper`** | Defines Retrofit API endpoints and configures the Retrofit instance. |
| **Model** | **`MessageApiJsonData`** | Data model mapping the JSON structure of the API response. |

---

## 🧠 Reactive State Management

The **`UiState`** sealed class manages state transitions:
```kotlin
sealed class UiState {
    object Loading : UiState()
    data class Success(val data: MessageApiJsonData) : UiState()
    data class Error(val message: String) : UiState()
}
```

The ViewModel exposes this state as a StateFlow, observed in Compose with **`collectAsState()`**:
- **`val state = viewModel.uiState.collectAsState()`**

---

## 🧩 Dependencies

Add the following to your build.gradle.kts:

```
// Jetpack Compose
implementation("androidx.compose.ui:ui:1.7.0")
implementation("androidx.compose.material3:material3:1.3.0")
implementation("androidx.activity:activity-compose:1.9.0")

// Retrofit + Gson
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// Coroutines + Lifecycle + Flow
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.3")
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.3")

// Optional: Logging
implementation("com.squareup.okhttp3:logging-interceptor:5.0.0-alpha.11")
```

---

## 📱 UI Showcase

The app displays:
- A list of dog breeds.
- Each breed card shows sub-breeds if available.
- A clean, Material 3 styled UI built entirely with Compose.


## 🧭 Future Enhancements
- Add Room Database for offline caching.
- Implement Hilt for dependency injection.
- Add pull-to-refresh or pagination.
- Introduce error retry mechanisms and network monitoring.
- Unit test coverage with JUnit & MockK.

## 📚 References
- [Dog CEO API](https://dog.ceo/api).
- [Jetpack Compose Docs](https://developer.android.com/compose).
- [Retrofit Documentation](https://square.github.io/retrofit/).
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html).
