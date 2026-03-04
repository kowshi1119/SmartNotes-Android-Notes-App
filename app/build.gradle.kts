plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.example.smartnotes"
    compileSdk = 35 // Target API 35:contentReference[oaicite:11]{index=11}

    defaultConfig {
        applicationId = "com.example.smartnotes"
        minSdk = 23  // minSdk ≥ 23 is required for many AndroidX libraries:contentReference[oaicite:12]{index=12}
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
    buildFeatures {
        compose = true
    }
    packaging {
        resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" }
    }
}

dependencies {
    // Compose BOM – December 2025 release:contentReference[oaicite:13]{index=13}
    implementation(platform("androidx.compose:compose-bom:2025.12.00"))

    // Compose & Material3
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material")
    implementation("androidx.compose.material:material-icons-extended")
    debugImplementation("androidx.compose.ui:ui-tooling")

    // Core AndroidX
    implementation("androidx.core:core-ktx:1.13.0")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")

    // Material Components for Android (styles used in themes.xml)
    implementation("com.google.android.material:material:1.10.0")

    // Navigation Compose 2.9.6:contentReference[oaicite:14]{index=14}
    implementation("androidx.navigation:navigation-compose:2.9.6")

    // Coroutines 1.10.2:contentReference[oaicite:15]{index=15}
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")

    // Room 2.8.4:contentReference[oaicite:16]{index=16}
    implementation("androidx.room:room-runtime:2.8.4")
    implementation("androidx.room:room-ktx:2.8.4")
    kapt("androidx.room:room-compiler:2.8.4")

    // Hilt + Dagger Hilt (2.57.2 & androidx.hilt 1.3.0:contentReference[oaicite:17]{index=17})
    implementation("com.google.dagger:hilt-android:2.57.2")
    kapt("com.google.dagger:hilt-compiler:2.57.2")
    implementation("androidx.hilt:hilt-navigation-compose:1.3.0")

    // Compose Animations (version from BOM)
    implementation("androidx.compose.animation:animation")
    implementation("androidx.compose.animation:animation-graphics")

    // Accompanist System UI Controller 0.36.0 (latest as of Sep 2024):contentReference[oaicite:18]{index=18}
    implementation("com.google.accompanist:accompanist-systemuicontroller:0.36.0")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2025.12.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
}
