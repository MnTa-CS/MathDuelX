plugins {                                                 // BLOCK: top-level (whole project) plugins
    // Make the Android plugin known, but do NOT apply it here (the app module applies it)
    alias(libs.plugins.android.application) apply false
}
