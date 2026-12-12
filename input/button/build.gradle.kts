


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
//    namespace = "tz.co.asoft.academia.majestic.input.button"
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
        namespace = "tz.co.asoft.academia.majestic.input.button"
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
            api(projects.majesticTheme)?.because("We we need color types")
            api(projects.majesticScreen)?.because("Expandable button needs orientation")
            api(projects.majesticIcons)?.because("Buttons need Icons too")
            api(libs.symphony.input.text)?.because("We need text fields and the likes")
            implementation("dev.chrisbanes.haze:haze:1.7.2")?.because("Cool blur effect")
            implementation("dev.chrisbanes.haze:haze-materials:1.7.2")?.because("Cool blur effect")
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