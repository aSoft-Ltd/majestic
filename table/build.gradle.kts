plugins {
    id("com.android.kotlin.multiplatform.library")
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("org.jetbrains.compose")
    kotlin("plugin.compose")
    id("tz.co.asoft.library")
    alias(kotlinz.plugins.dokka)
}

description = "The majestic design system implementation from asoft"

//android {
//    namespace = "tz.co.asoft.academia.majestic.table"
//    compileSdk = androidx.versions.compile.sdk.get().toInt()
//    defaultConfig {
//        minSdk = 21 // because of the coil dependency has this as it's min sdk
//    }
//
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_17
//        targetCompatibility = JavaVersion.VERSION_17
//    }
//}

kotlin {
    android {
        namespace = "tz.co.asoft.academia.majestic.table"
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

    wasmJs { browser() }

    iosArm64()
    iosSimulatorArm64()

    macosArm64()

    sourceSets {
        commonMain.dependencies {
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.foundation)
            api(kotlinz.compose.material3)?.because("We need to access LocalContentColor")
            api(kotlinz.compose.material.icons.extended)?.because("We need default icons for table")
            api(libs.symphony.table)?.because("We need a table manager of some sorts")
            api(libs.cinematic.live.compose)?.because("We need to watchAsState")
            api(projects.majesticTheme)?.because("We need an instance of ColorPair")
            api(projects.majesticScreen)?.because("We need access to NoRippleInteractionSource")
        }

        commonTest.dependencies {
            implementation(libs.kommander.coroutines)
            implementation(kotlinz.compose.ui.test)
        }

        jvmTest.dependencies {
            implementation(compose.desktop.currentOs)
        }
    }
}
