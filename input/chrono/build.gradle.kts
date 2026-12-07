

plugins {
    id("com.android.kotlin.multiplatform.library")
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("org.jetbrains.compose")
    kotlin("plugin.compose")
    id("tz.co.asoft.library")
    alias(kotlinz.plugins.dokka)
}

description = "The majestic design system implementation from asoft for time, dates and calendars"

//android {
//    namespace = "tz.co.asoft.academia.majestic.input.chrono"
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
        namespace = "tz.co.asoft.academia.majestic.input.chrono"
        minSdk = 21 // because of the coil dependency has this as it's min sdk
        compileSdk { version = release(androidx.versions.compile.sdk.get().toInt()) }
    }

    jvm {
        tasks.withType<Test> {
            useJUnitPlatform()
        }
    }
//    js {
//        browser()
//        nodejs()
//    }

    wasmJs { browser() }

    iosArm64()
    iosSimulatorArm64()
//
//    macosArm64()

    sourceSets {
        commonMain.dependencies {
            api(projects.majesticTheme)
            api(projects.majesticScreen)
            api(projects.majesticInputChoice)
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.foundation)
            api(kotlinz.compose.material3)
            api(kotlinz.compose.material.icons.extended)
            api(libs.cinematic.live.compose)
            api(kotlinx.coroutines.core)
            api(libs.symphony.input.core)?.because("We need fields and forms")
            api(kotlinx.datetime)?.because("We need access to date time")
            api(libs.kiota.file.manager.core)?.because("Blog Editor needs to be able to pick images")
//            api(libs.kiota.file.compose)?.because("Blog Editor needs to be able to render pickerd images")
            // Remove this dependency when asoft libraries have been published afresh
            api("tz.co.asoft:kiota-file-compose:3.0.14-RC")?.because("Blog Editor needs to be able to render pickerd images")
//            implementation(libs.krono.kotlinx)
//            implementation(coil.compose)
//            implementation(coil.network.ktor)
            api(kotlinz.compose.resources)
        }

        commonTest.dependencies {
            implementation(libs.kommander.coroutines)
            implementation(kotlinz.compose.ui.test)
        }

        androidMain.dependencies {
//            implementation("tz.co.asoft:kiota-file-compose-android:${libs.versions.asoft.get()}")?.because("We need ComponentActivity for android file picker")
//            implementation(androidx.activity.ktx)?.because("We need ComponentActivity for android file picker")
        }
    }
}
