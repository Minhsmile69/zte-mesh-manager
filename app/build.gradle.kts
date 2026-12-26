plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.minhsmile05.ztef6601pmanager"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.minhsmile05.ztef6601pmanager"
        minSdk = 23
        targetSdk = 35
        versionCode = 114
        versionName = "1.0"
    }

    // Keep Java and Kotlin bytecode targets aligned for Newly's release build.
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
