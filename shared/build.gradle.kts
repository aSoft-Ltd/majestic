

plugins {
    id("com.android.kotlin.multiplatform.library")
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("org.jetbrains.compose")
    kotlin("plugin.compose")
    id("tz.co.asoft.library")
    alias(kotlinz.plugins.dokka)
}

description = "The shared module - Reusable dashboard components"

//android {
//    namespace = "tz.co.asoft.academia.majestic.shared"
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
        namespace = "tz.co.asoft.academia.majestic.shared"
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
    iosTargets()

    sourceSets {
        commonMain.dependencies {
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.foundation)
            api(kotlinz.compose.material3)?.because("We need to access LocalContentColor")
            api(kotlinz.compose.material.icons.extended)?.because("We need default icons for table")
            api(libs.symphony.table)?.because("We need a table manager of some sorts")
            api(libs.cinematic.live.compose)?.because("We need to watchAsState")
            api(projects.majesticIcons)
            api(projects.majesticTheme)?.because("We need an instance of ColorPair")
            api(projects.majesticScreen)?.because("We need access to NoRippleInteractionSource")
            api(projects.majesticSizes)?.because("We need sizes for text, gaps, radius, icons and alpha")
            api(kotlinz.compose.material.icons.extended)
            api(libs.kiota.file.manager.core)
            api(projects.majesticInputCore)
            api(projects.majesticInputChoice)
            api(projects.majesticLayouts)
            api(projects.majesticInputButton)
            api(projects.majesticInputText)
            api(projects.majesticInputChoice)
            api(projects.majesticInputColor)
            api(projects.majesticInputPhone)
            api(projects.majesticInputChrono)?.because("We need good ui for date, time and calendar pickers")
            api(projects.majesticTable)
            api(projects.majesticGraphs)
            api(projects.majesticScreen)
            api(projects.majesticDrawers)
            api(projects.majesticLoaders)
            api(projects.majesticOverlays)
            api(libs.nation.flags.compose)
            api(libs.nation.countries)
            api(libs.nation.currencies)
            api(libs.captain.router.compose.core)
            api(github.compottie)
            api(github.compottie.dot)
            api(github.compottie.network)
            api(github.compottie.resources)
            api(kotlinx.datetime)?.because("Required for date time picker")
            implementation(libs.cinematic.live.compose)
            implementation(kotlinx.coroutines.core)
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