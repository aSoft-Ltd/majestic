package majestic.shared.tools.breadcrumbs

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

class CrumbBuilder internal constructor() {
    internal val crumbs = mutableListOf<Crumb>()
    fun crumb(label: String, onClick: (() -> Unit)? = null) {
        crumbs.add(Crumb(label, onClick))
    }
}

fun buildCrumbs(builder: CrumbBuilder.() -> Unit): List<Crumb> {
    val container = CrumbBuilder()
    builder(container)
    return container.crumbs
}

@Composable
fun rememberCrumbs(
    key1: Any? = Unit,
    key2: Any? = Unit,
    key3: Any? = Unit,
    builder: CrumbBuilder.() -> Unit
): List<Crumb> = remember(key1, key2, key3) {
    val container = CrumbBuilder()
    builder(container)
    container.crumbs
}
