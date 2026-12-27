plugins { id("com.android.application") }

android {
    namespace = "id.moneta.companion"
    compileSdk = 35
    defaultConfig {
        applicationId = "id.moneta.companion"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "1.0.0"
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
