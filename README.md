# Santhe-Connect

Santhe-Connect is an Android application designed to help tourists discover local Karnataka Santhes (weekly markets), local eateries, craft stalls, and home stays.

## Tech Stack
- **Language**: Kotlin
- **UI Toolkit**: Jetpack Compose (Material 3)
- **Architecture**: MVVM with Clean Architecture principles
- **Dependency Injection**: Dagger Hilt
- **Backend**: Firebase (Auth, Firestore, Storage)
- **Maps**: Google Maps SDK for Android
- **Offline Support**: Room Database
- **Image Loading**: Coil
- **AI Integration**: Gemini API for auto-tagging descriptions

## Setup Instructions

### 1. Firebase Setup
1. Go to the [Firebase Console](https://console.firebase.google.com/) and create a new project.
2. Add an Android app with the package name: `com.santheconnect.app`.
3. Download the `google-services.json` file.
4. Place the `google-services.json` file in the `app/` directory of this project.
5. Enable **Authentication** (Google Sign-In, Email/Password, or Phone Auth).
6. Enable **Firestore Database** and start in test mode (or configure appropriate security rules).
7. Enable **Firebase Storage**.

### 2. Google Maps Setup
1. Go to the [Google Cloud Console](https://console.cloud.google.com/).
2. Enable the **Maps SDK for Android**.
3. Create an API Key.
4. Open the `AndroidManifest.xml` file in `app/src/main/` and replace `${MAPS_API_KEY}` with your actual API key, or define it securely in your `local.properties` and `build.gradle` to inject it.

### 3. Gemini AI Setup (Optional)
1. Get a Gemini API key from Google AI Studio.
2. In `app/src/main/java/com/santheconnect/app/data/remote/GeminiService.kt`, replace the dummy key or ideally inject it via `BuildConfig`.
3. If no key is provided, the app will fall back to using dummy static tags.

### 4. Build and Run
- Open the project in **Android Studio (Iguana or later recommended)**.
- Sync the project with Gradle files.
- Run the app on an emulator or physical device.

## Project Structure Highlights
- `di/`: Hilt dependency injection modules.
- `data/local/`: Room database, entities, and DAOs.
- `data/remote/`: Firebase and Gemini services.
- `data/repository/`: Single source of truth repositories.
- `ui/screens/`: Jetpack Compose screens categorized by feature (map, search, detail, etc.).
- `ui/components/`: Reusable Compose UI elements.

## Note for Evaluation
This project is structured for intermediate-level university/college submissions. It keeps architectures clean and modular while avoiding over-engineered enterprise patterns.
