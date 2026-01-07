# TaskSync - Firestore CRUD + Sync App

Below is a clean, Android Studio–runnable refactor of the same Firestore CRUD + sync app using modern Android development practices.

## Fixed Issues

### kapt is unresolved - RESOLVED ✓

**Problem:** The project was encountering "kapt is unresolved" error during build.

**Root Cause:** The `kotlin-kapt` plugin was not applied in the app's build.gradle.kts file.

**Solution Applied:**
1. Added `id("org.jetbrains.kotlin.kapt")` to the plugins block in `app/build.gradle.kts`
2. Updated annotation processor dependencies to use `kapt` instead of `annotationProcessor`:
   - Changed Room annotation processor from `annotationProcessor` to `kapt`
   - Example: `kapt("androidx.room:room-compiler:$roomVersion")`
3. Added kapt optimization properties in `gradle.properties`:
   - `kapt.incremental.apt=true`
   - `kapt.use.worker.api=true`

**Key Points:**
- The `kotlin-kapt` plugin must be applied **before** using any `kapt()` dependencies
- All annotation processors in Kotlin projects should use `kapt()` instead of `annotationProcessor()`
- Common libraries requiring kapt: Room, Dagger/Hilt, Data Binding, etc.

## Project Structure

```
tasksync/
├── app/
│   ├── build.gradle.kts          # ✓ kapt plugin configured
│   ├── google-services.json      # Firebase configuration
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/com/ramesh/tasksync/
│           ├── MainActivity.kt
│           └── ui/theme/
├── build.gradle.kts              # Project-level build file
├── settings.gradle.kts           # Project settings
└── gradle.properties             # ✓ kapt optimizations enabled
```

## Key Dependencies

- **Kotlin**: 1.9.20
- **Compose**: BOM 2023.10.01
- **Room**: 2.6.1 (with kapt for annotation processing)
- **Firebase**: BOM 32.7.0
- **Coroutines**: 1.7.3

## Build Instructions

1. Ensure you have Android Studio Hedgehog or later installed
2. Open the project in Android Studio
3. Sync Gradle files (the kapt plugin will now be recognized)
4. Build the project: `./gradlew build` or use Android Studio's build button

## Firebase Setup

⚠️ **IMPORTANT:** The project includes a **PLACEHOLDER** `google-services.json` file with dummy values that will NOT work for actual Firebase features.

To use real Firebase services:

1. Create a project in [Firebase Console](https://console.firebase.google.com/)
2. Add an Android app with package name: `com.ramesh.tasksync`
3. Download the real `google-services.json` file
4. Replace the placeholder file in `app/google-services.json`
5. Enable Firestore and Authentication in Firebase Console

See `app/GOOGLE_SERVICES_README.txt` for more details.

## Common Issues

### kapt not found
- Make sure the `kotlin-kapt` plugin is in the plugins block
- Verify Kotlin version matches across all modules

### Sync failed
- Check internet connection (gradle needs to download dependencies)
- Clear gradle cache: `./gradlew clean --no-daemon --refresh-dependencies`

### Firebase errors
- Ensure `google-services.json` is properly configured
- Check that `google-services` plugin is applied in app/build.gradle.kts
