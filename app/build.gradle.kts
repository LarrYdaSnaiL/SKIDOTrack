plugins {
    alias(libs.plugins.androidApplication)
}

android {
    signingConfigs {
        create("release") {
            storeFile = file("C\\:\\\\Users\\\\rafif\\\\StudioProjects\\\\SKIDOTrack\\\\app\\\\release.SusaidSekuad.jks")
            storePassword = "susaidsekuad24"
            keyAlias = "SusaidSekuad"
            keyPassword = "susaidsekuad24"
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
            signingConfig = signingConfigs.getByName("release")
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