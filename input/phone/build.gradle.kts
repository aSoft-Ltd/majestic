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
//    namespace = "tz.co.asoft.academia.majestic.input.phone"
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
        namespace = "tz.co.asoft.academia.majestic.input.phone"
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
            api(projects.majesticInputChoice)
            api(libs.sim.core)
            api(libs.symphony.input.phone)?.because("We need choice fields to choose from")
            api(libs.nation.flags.compose)?.because("We need to render flags while selecting country dialing code")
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
