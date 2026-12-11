plugins {
    // AGP 9 incluye el soporte de Kotlin integrado.
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.practica01s9appmovil"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.practica01s9appmovil"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.drawerlayout)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation(libs.circleimageview)
}
