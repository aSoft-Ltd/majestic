pluginManagement {
    includeBuild("../build-logic")
}

plugins {
    id("multimodule")
}

fun includeSubs(base: String, path: String = base, vararg subs: String) {
    subs.forEach {
        include(":$base-$it")
        project(":$base-$it").projectDir = File("$path/$it")
    }
}

rootProject.name = "majestic"

includeSubs("majestic", ".", "theme", "table", "graphs", "drawers", "screen", "loaders", "overlays", "users", "payments", "shared", "layouts", "tokens")

include(":majestic-icons")
project(":majestic-icons").projectDir = File("icons/assorted")
includeSubs("majestic-input", "input", "core", "text", "color", "choice", "phone", "chrono", "button")
includeSubs(
    "majestic-icons-hugeicons",
    "icons/hugeicons",
    "core",
    "stroke-standard",
    "stroke-rounded",
    "stroke-sharp",
    "solid-standard",
    "solid-rounded",
    "solid-sharp",
    "bulk",
    "duotone",
    "twotone"
)