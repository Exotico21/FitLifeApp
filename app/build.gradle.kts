plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp") // 👈 Para que funcione Room (Base de Datos)
}

android {
    // ⚠️ Reemplaza esto con tu paquete real
    namespace = "com.tuempresa.fitlife"
    compileSdk = 34

    defaultConfig {
        // ⚠️ Reemplaza esto con tu paquete real
        applicationId = "com.tuempresa.fitlife"
        minSdk = 26 // Min SDK 26 está bien para este proyecto
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        compose = true // 👈 Activa Jetpack Compose
    }
    composeOptions {
        // ⚠️ Esta versión puede cambiar, pero 1.5.1 es estable con Kotlin 1.9.0
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packagingOptions {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    // ========================================
    // CORE KTX (Básicos de Android)
    // ========================================
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")
    implementation("androidx.activity:activity-compose:1.9.0")

    // ========================================
    // JETPACK COMPOSE (UI)
    // ========================================
    implementation(platform("androidx.compose:compose-bom:2024.05.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended") // Para más íconos

    // ========================================
    // NAVEGACIÓN (IE3.2)
    // ========================================
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")

    // ========================================
    // NETWORKING - API (IE3.8)
    // ========================================
    // Retrofit (Cliente REST)
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    // OkHttp (Cliente HTTP y Logging)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // ========================================
    // COROUTINES (Asincronía)
    // ========================================
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.0")

    // ========================================
    // PERSISTENCIA LOCAL (IE3.6)
    // ========================================
    // 1. DataStore (Para el Token JWT)
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // 2. Room (Para el CRUD de Progreso)
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1") // Para Coroutines
    ksp("androidx.room:room-compiler:2.6.1") // Procesador de anotaciones

    // ========================================
    // RECURSOS NATIVOS (IE3.7)
    // ========================================
    // 1. Carga de Imágenes (Coil)
    implementation("io.coil-kt:coil-compose:2.6.0")

    // 2. Selector de Fotos (Cámara/Galería)
    implementation("androidx.activity:activity-result-contracts:1.9.0")
    // (El de Notificaciones usa APIs del Core KTX)

    // ========================================
    // TESTING (Opcional por ahora)
    // ========================================
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.05.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}