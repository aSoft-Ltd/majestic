
import com.android.build.api.withAndroid
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSetTree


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
//    namespace = "tz.co.asoft.academia.majestic.screen"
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
    applyHierarchyTemplate {
        sourceSetTrees(KotlinSourceSetTree.main, KotlinSourceSetTree.test)
        common {
            withAndroid()
            group("skiko") {
                withJvm()
                withJs()
                withWasmJs()
                withIosArm64()
                withIosSimulatorArm64()
                withMacosArm64()
            }
        }
    }

    android {
        namespace = "tz.co.asoft.academia.majestic.screen"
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
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.foundation)
            api(kotlinx.serialization.core)
            api(kotlinx.coroutines.core)?.because("We need to setup the supervisor job for a http polling connection")
            api(ktor.client.core)?.because("We need the HttpConnectionVerifier to make http calls to verify the connection")
            api(libs.cinematic.live.core)?.because("Connection observer requires to communicate its state")
        }

        androidMain.dependencies {
            implementation(kotlinz.compose.runtime)
            implementation(kotlinz.compose.ui.core)
            implementation("androidx.window:window:1.3.0")?.because("We need WindowMetricsCalculator for modern screen size calculation")
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.kommander.core)
            implementation(libs.kommander.coroutines)
        }

        jvmTest.dependencies {
            api(ktor.client.cio)?.because("We need to test if we can verify an active connection")
            implementation(kotlin("test-junit5"))
        }
    }
}
