plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
// ВАЖНО: Для Kotlin 2.0+ нужен этот плагин
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21"
}

android {
    namespace = "com.clinic.app.wear"
    compileSdk = 34


    defaultConfig {
        applicationId = "com.clinic.app.wear"
        minSdk = 30
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    buildFeatures {
        compose = true
    }

// В Kotlin 2.0 блок composeOptions с версией компилятора больше НЕ НУЖЕН
// Мы его удалили, так как версию теперь управляет плагин org.jetbrains.kotlin.plugin.compose
}

dependencies {
// Обновляем версии зависимостей для совместимости с Kotlin 2.0
    implementation("com.google.android.gms:play-services-wearable:18.1.0")


// Используем более свежий BOM (Bill of Materials)
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.wear.compose:compose-material:1.3.1")
    implementation("androidx.wear.compose:compose-foundation:1.3.1")

    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.core:core-splashscreen:1.0.1")

    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}