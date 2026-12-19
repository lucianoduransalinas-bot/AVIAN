import java.io.File

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

android {
    namespace = "cl.nexus.avian"
    compileSdk = 34

    defaultConfig {
        applicationId = "cl.nexus.avian"
        minSdk = 24
        targetSdk = 34
        versionCode = 8
        versionName = "1.7"
    }

    // Firma: las credenciales NO están en el repositorio. Se leen de variables de entorno
    // que el flujo de GitHub Actions carga desde los "Secrets". Sin ellas, se usa la llave debug temporal.
    val keystoreFile = System.getenv("AVIAN_KEYSTORE_FILE")?.let { File(it) }?.takeIf { it.exists() }
    signingConfigs {
        if (keystoreFile != null) {
            create("avian") {
                storeFile = keystoreFile
                storePassword = System.getenv("AVIAN_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("AVIAN_KEY_ALIAS")
                keyPassword = System.getenv("AVIAN_KEY_PASSWORD")
            }
        }
    }
    val avianSigning = signingConfigs.findByName("avian")

    buildTypes {
        getByName("debug") {
            if (avianSigning != null) signingConfig = avianSigning
        }
        release {
            isMinifyEnabled = false
            if (avianSigning != null) signingConfig = avianSigning
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.09.00")
    implementation(composeBom)
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")
    implementation("androidx.navigation:navigation-compose:2.8.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.5")
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")
    implementation("io.coil-kt:coil-compose:2.7.0")
    // CameraX: dependencias listas para la futura captura con cámara (AVIAN 2.0)
    implementation("androidx.camera:camera-core:1.3.4")
    implementation("androidx.camera:camera-camera2:1.3.4")
    implementation("androidx.camera:camera-lifecycle:1.3.4")
    implementation("androidx.camera:camera-view:1.3.4")
    testImplementation("junit:junit:4.13.2")
}
