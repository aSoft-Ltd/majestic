


plugins {
    id("com.android.kotlin.multiplatform.library")
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("org.jetbrains.compose")
    kotlin("plugin.compose")
    id("tz.co.asoft.library")
    alias(kotlinz.plugins.dokka)
}

description = "Majestic extention of different kind of overlays like modals, popups and dialogs"

//android {
//    namespace = "tz.co.asoft.academia.majestic.overlays"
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
        namespace = "tz.co.asoft.academia.majestic.overlays"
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

    wasmJs { browser() } // until coil and kotlinx-datetime supports this, we ain't gonna
    iosTargets()

    sourceSets {
        commonMain.dependencies {
            api(projects.majesticTheme)
            api(projects.majesticInputCore)
            api(projects.majesticScreen)
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.resources)?.because("We need to model menu items with action menus")
            api(kotlinz.compose.foundation)
            api(projects.majesticIcons)
            api(projects.majesticInputButton)
            api(projects.majesticInputCore)
            api(kotlinz.compose.material3)?.because("We need to provide icons for default Navigation drawer header")
            api(kotlinz.compose.material.icons.extended)?.because("We need to provide icons for default Navigation drawer header")
        }
    }
}