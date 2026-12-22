
apply(plugin = "com.android.application")
apply(plugin = "org.jetbrains.kotlin.android")

android {
    namespace = "com.rivalsboost"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rivalsboost"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
