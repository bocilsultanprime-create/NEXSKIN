plugins {
id("com.android.application")
id("org.jetbrains.kotlin.android")
}

android {
namespace = "com.nexskin.app"
compileSdk = 35

defaultConfig {
    applicationId = "com.nexskin.app"
    minSdk = 23
    targetSdk = 35
    versionCode = 1
    versionName = "1.0.0"
}

buildTypes {
    debug {
        isDebuggable = true
    }

    release {
        isMinifyEnabled = false
    }
}

}
