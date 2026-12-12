plugins {
    id("com.android.kotlin.multiplatform.library")
    kotlin("multiplatform")
    id("org.jetbrains.compose")
    kotlin("plugin.compose")
    id("tz.co.asoft.library")
}

description = "Hugeicons stroke-standard icons"

compose.resources {
    publicResClass = true
    packageOfResClass = "majestic.hugeicons.stroke.standard"
}

kotlin {
    android {
        namespace = "tz.co.asoft.majestic.hugeicons.stroke.standard"
        minSdk = 21
        compileSdk { version = release(androidx.versions.compile.sdk.get().toInt()) }
        androidResources {
            enable = true
        }
    }
    jvm()
    wasmJs { browser() }
    iosTargets()
    sourceSets {
        commonMain.dependencies {
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.resources)
        }
    }
}