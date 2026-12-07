plugins {
    id("com.android.kotlin.multiplatform.library")
    kotlin("multiplatform")
    id("org.jetbrains.compose")
    kotlin("plugin.compose")
    id("tz.co.asoft.library")
}

description = "Hugeicons: the HugeIcon composable and the generated icon names"

kotlin {
    android {
        namespace = "tz.co.asoft.majestic.hugeicons"
        minSdk = 21
        compileSdk { version = release(androidx.versions.compile.sdk.get().toInt()) }
    }
    jvm()
    wasmJs { browser() }
    iosTargets()
    sourceSets {
        commonMain.dependencies {
            api(kotlinz.compose.runtime)
            api(kotlinz.compose.material3)?.because("HugeIcon draws with Icon and LocalContentColor")
            api(kotlinz.compose.resources)
            implementation(projects.majesticIconsHugeiconsStrokeStandard)
            implementation(projects.majesticIconsHugeiconsStrokeRounded)
            implementation(projects.majesticIconsHugeiconsStrokeSharp)
            implementation(projects.majesticIconsHugeiconsSolidStandard)
            implementation(projects.majesticIconsHugeiconsSolidRounded)
            implementation(projects.majesticIconsHugeiconsSolidSharp)
            implementation(projects.majesticIconsHugeiconsBulk)
            implementation(projects.majesticIconsHugeiconsDuotone)
            implementation(projects.majesticIconsHugeiconsTwotone)
        }
    }
}