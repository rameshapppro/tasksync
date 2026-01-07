# KAPT "Unresolved" Error - Fix Documentation

## Problem Statement

When building an Android project with Kotlin, you may encounter an error like:
```
Unresolved reference: kapt
```
or
```
Could not find method kapt() for arguments...
```

This error occurs when trying to use `kapt()` for annotation processor dependencies without properly configuring the Kotlin Annotation Processing Tool (KAPT) plugin.

## Root Cause

The error happens because:
1. The `kotlin-kapt` Gradle plugin is not applied to the module
2. Gradle doesn't recognize `kapt()` as a valid dependency configuration without the plugin

## Solution

### Step 1: Apply the kotlin-kapt Plugin

In your module's `build.gradle.kts` file, add the plugin to the `plugins` block:

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.kapt")  // ← Add this line
}
```

**Important:** The plugin must be added **before** you use any `kapt()` dependencies in the `dependencies` block.

### Step 2: Use kapt for Annotation Processors

Replace any `annotationProcessor()` dependencies with `kapt()`:

**Before (Java style - won't work in Kotlin):**
```kotlin
dependencies {
    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")  // ✗ Wrong for Kotlin
}
```

**After (Kotlin with kapt):**
```kotlin
dependencies {
    implementation("androidx.room:room-runtime:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")  // ✓ Correct for Kotlin
}
```

### Step 3: (Optional) Enable kapt Optimizations

Add these properties to your `gradle.properties` file to improve kapt performance:

```properties
kapt.incremental.apt=true
kapt.use.worker.api=true
```

## Common Libraries Requiring kapt

Here are common Android libraries that require annotation processing with kapt:

### Room Database
```kotlin
val roomVersion = "2.6.1"
implementation("androidx.room:room-runtime:$roomVersion")
implementation("androidx.room:room-ktx:$roomVersion")
kapt("androidx.room:room-compiler:$roomVersion")
```

### Dagger 2
```kotlin
implementation("com.google.dagger:dagger:2.48")
kapt("com.google.dagger:dagger-compiler:2.48")
```

### Hilt (Dependency Injection)
```kotlin
plugins {
    id("com.google.dagger.hilt.android")
    id("org.jetbrains.kotlin.kapt")
}

dependencies {
    implementation("com.google.dagger:hilt-android:2.48")
    kapt("com.google.dagger:hilt-compiler:2.48")
}
```

### Moshi (JSON Parsing)
```kotlin
implementation("com.squareup.moshi:moshi-kotlin:1.15.0")
kapt("com.squareup.moshi:moshi-kotlin-codegen:1.15.0")
```

### Data Binding
```kotlin
android {
    buildFeatures {
        dataBinding = true
    }
}
// No explicit kapt dependency needed - handled by Android Gradle Plugin
```

## Verification

After applying the fix, sync your Gradle files:

1. **Android Studio:** Click "Sync Now" in the notification bar or use `File → Sync Project with Gradle Files`
2. **Command Line:** Run `./gradlew build` or `./gradlew assembleDebug`

The project should now build without kapt errors.

## Troubleshooting

### Issue: Still getting kapt errors after adding the plugin

**Solution:** Ensure the plugin is added to the correct build.gradle.kts file (usually the app module, not the project root).

### Issue: kapt is slow

**Solutions:**
1. Enable incremental annotation processing in gradle.properties:
   ```properties
   kapt.incremental.apt=true
   ```
2. Use kapt worker API:
   ```properties
   kapt.use.worker.api=true
   ```
3. Consider migrating to KSP (Kotlin Symbol Processing) if the library supports it

### Issue: Version conflicts

**Solution:** Ensure your Kotlin version is compatible with the libraries you're using:
```kotlin
// In project-level build.gradle.kts
plugins {
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
}
```

## Migration to KSP (Future-Proofing)

Google and JetBrains recommend migrating from kapt to KSP (Kotlin Symbol Processing) for better build performance:

```kotlin
plugins {
    id("com.google.devtools.ksp") version "1.9.20-1.0.14"
}

dependencies {
    // Room with KSP
    ksp("androidx.room:room-compiler:2.6.1")
}
```

Note: Not all libraries support KSP yet. Check library documentation for KSP support.

## Summary

To fix "kapt is unresolved":
1. ✓ Add `id("org.jetbrains.kotlin.kapt")` to plugins block
2. ✓ Use `kapt()` instead of `annotationProcessor()` for dependencies
3. ✓ Enable kapt optimizations in gradle.properties
4. ✓ Sync Gradle and rebuild

This fix has been applied to the TaskSync project's `app/build.gradle.kts` file.
