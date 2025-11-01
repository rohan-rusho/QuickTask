plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.wFiniksBrowser_12970912"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.wFiniksBrowser_12970912"
        minSdk = 24
        targetSdk = 36
        versionCode = 1555449678
        versionName = "6.7.8"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}