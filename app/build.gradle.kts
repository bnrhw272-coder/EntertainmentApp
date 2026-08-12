plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.entertainmentapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.entertainmentapp"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
