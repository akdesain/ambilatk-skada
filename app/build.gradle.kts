plugins {
    id("com.android.application")
}

android {
    namespace = "id.sch.smkn2mks.ambilatk"
    compileSdk = 36

    defaultConfig {
        applicationId = "id.sch.smkn2mks.ambilatk"
        minSdk = 24
        targetSdk = 36
        versionCode = 11
        versionName = "1.0.1"
    }

    signingConfigs {
        create("release") {
            storeFile = file("ambilatk-release-upload.jks")
            storePassword = "SkadaATK2026!"
            keyAlias = "ambilatk-upload"
            keyPassword = "SkadaATK2026!"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}
