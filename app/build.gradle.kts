import java.util.Properties

plugins {
    alias(libs.plugins.androidApplication)
}

val keystoreProps = Properties().apply {
    val file = rootProject.file("keystore.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

android {
    signingConfigs {
        val ksPath = keystoreProps.getProperty("storeFile") ?: System.getenv("KEYSTORE_FILE")
        val ksPass = keystoreProps.getProperty("storePassword") ?: System.getenv("KEYSTORE_PASSWORD")
        val kAlias = keystoreProps.getProperty("keyAlias") ?: System.getenv("KEY_ALIAS")
        val kPass = keystoreProps.getProperty("keyPassword") ?: System.getenv("KEY_PASSWORD")
        if (!ksPath.isNullOrBlank() && !ksPass.isNullOrBlank() && !kAlias.isNullOrBlank() && !kPass.isNullOrBlank()) {
            create("release") {
                storeFile = file(ksPath)
                storePassword = ksPass
                keyAlias = kAlias
                keyPassword = kPass
            }
        }
    }
    namespace = "com.skidotrack.skidotrack"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.skidotrack.skidotrack"
        minSdk = 24
        targetSdk = 34
        versionCode = 8
        versionName = "2.1.1-release"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "API_BASE_URL", "\"https://skidotrack.rafifauzan.site/\"")
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.findByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp)
    implementation(libs.library)
    implementation(libs.glide)
    implementation(libs.mpandroidchart)
    implementation(libs.threetenabp)
    implementation(libs.app.update)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}