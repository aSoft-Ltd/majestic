


plugins {
    id("com.android.kotlin.multiplatform.library")
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("org.jetbrains.compose")
    kotlin("plugin.compose")
    id("tz.co.asoft.library")
    alias(kotlinz.plugins.dokka)
}

description = "Different loaders that can be used"

//android {
//    namespace = "tz.co.asoft.academia.majestic.loaders"
//    compileSdk = androidx.versions.compile.sdk.get().toInt()
//    defaultConfig {
//        minSdk = 21 // because of the coil dependency has this as it's min sdk
//
//    }
//
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_17
//        targetCompatibility = JavaVersion.VERSION_17
//    }
//}

kotlin {
    android {
        namespace = "tz.co.asoft.academia.majestic.loaders"
        minSdk = 21 // because of the coil dependency has this as it's min sdk
        compileSdk { version = release(androidx.versions.compile.sdk.get().toInt()) }
    }

    jvm {
        tasks.withType<Test> {
            useJUnitPlatform()
        }
    }
    js {
        browser()
        nodejs()
    }

    wasmJs { browser() } // until coil and kotlinx-datetime supports this, we ain't gonna

    iosArm64()
    iosSimulatorArm64()

    macosArm64()

    sourceSets {
        commonMain.dependencies {
            api(projects.majesticScreen)
            api(projects.majesticTheme)
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.foundation)
            api(kotlinz.compose.material3)?.because("We need to provide icons for default Navigation drawer header")
        }
    }
}

