// Este es el build.gradle.kts (Raíz del Proyecto)

plugins {
    // Estas líneas probablemente ya existen
    id("com.android.application") version "8.3.0" apply false // ⚠️ La versión puede variar
    id("org.jetbrains.kotlin.android") version "1.9.10" apply false // ⚠️ La versión puede variar

    // -----------------------------------------------------------
    // 👈 AGREGA ESTA LÍNEA
    // -----------------------------------------------------------
    // La versión de KSP debe coincidir con tu versión de Kotlin.
    // Si usas Kotlin 1.9.10, esta es la versión correcta de KSP.
    id("com.google.devtools.ksp") version "1.9.10-1.0.13" apply false
}