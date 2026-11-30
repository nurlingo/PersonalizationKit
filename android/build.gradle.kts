// PersonalizationKit for Android, as a library module an app includes from this repository
// (a submodule), so every app runs the same code:
//
//   settings.gradle.kts:
//     include(":personalizationkit")
//     project(":personalizationkit").projectDir = file("../PersonalizationKit/android")
//   app/build.gradle.kts:
//     implementation(project(":personalizationkit"))
//
// The app's build provides the Android Gradle plugin; this file names no versions.

plugins {
    id("com.android.library")
}

// AGP 9 compiles Kotlin itself; older AGP needs the Kotlin Android plugin, which the app's
// build has on its classpath.
if (com.android.Version.ANDROID_GRADLE_PLUGIN_VERSION.substringBefore('.').toInt() < 9) {
    apply(plugin = "org.jetbrains.kotlin.android")
}

android {
    namespace = "com.personalizationkit"
    compileSdk = 35

    defaultConfig {
        minSdk = 21
        // Gson reads and writes the logs and the learner by field name.
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

tasks.withType(org.jetbrains.kotlin.gradle.tasks.KotlinCompile::class.java).configureEach {
    compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
}

dependencies {
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    // LearnerService.didMerge
    api("androidx.lifecycle:lifecycle-livedata:2.8.7")
}
