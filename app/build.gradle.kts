plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

//    alias(libs.plugins.ksp)
////    alias(libs.plugins.hilt)
//    alias(libs.plugins.googleServices)
}

android {
    namespace = "com.example.kana_platform_mobile"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.kana_platform_mobile"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Networking
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.moshi)
    implementation(libs.moshi.kotlin)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)

    // Async
    implementation(libs.kotlinx.coroutines.android)

    // Navigation & State
    implementation(libs.navigation.compose)
    implementation(libs.lifecycle.viewmodel.compose)

    // Gambar
    implementation(libs.coil.compose)

    // Simpen Token
    implementation(libs.datastore.preferences)

    // Lokasi (GPS)
    implementation(libs.play.services.location)

    // QR Code
    implementation(libs.zxing.android.embedded)
    implementation(libs.zxing.core)

    // Permission
    implementation(libs.accompanist.permissions)

    // Push Notification (Firebase)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.messaging)

//    // DI - Hilt
//    implementation(libs.hilt.android)
//    ksp(libs.hilt.compiler)
//    implementation(libs.hilt.navigation.compose)
}