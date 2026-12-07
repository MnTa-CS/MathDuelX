// Tools Gradle uses to build the app
plugins {
    alias(libs.plugins.android.application)
}

// Android settings
android {

    // Package name, also used for the generated R class
    namespace = "com.example.mathduel"

    // Android version the code is compiled against
    compileSdk {
        version = release(37)
    }

    // How the app is identified
    defaultConfig {
        applicationId = "com.example.mathduel"

        // Oldest Android version the app runs on (Android 7.0)
        minSdk = 24

        // Android version the app is designed for
        targetSdk = 34

        // Version number for Android (versionCode) and for people (versionName)
        versionCode = 1
        versionName = "1.0"
    }

    // Java language level
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

// Libraries the app uses
dependencies {

    // AppCompatActivity (base class of our screens)
    implementation(libs.androidx.appcompat)

    // lifecycleScope (coroutines)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // Coil: downloads images from the internet
    implementation(libs.coil)

    // JUnit: only for unit tests, not shipped in the app
    testImplementation(libs.junit)
}
