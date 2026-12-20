plugins {
    id("com.android.application")
}

android {
    namespace = "id.sch.smkn2mks.ambilatk"
    compileSdk = 35

    defaultConfig {
        applicationId = "id.sch.smkn2mks.ambilatk"
        minSdk = 24
        targetSdk = 35
        versionCode = 10
        versionName = "1.0"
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
