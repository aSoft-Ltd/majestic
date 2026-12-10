package majestic.shared.tools.breadcrumbs

import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.sp
import composex.screen.orientation.ScreenOrientation
import majestic.dropdown.DropdownColors
import majestic.sizes.Sizes

@Composable
fun Breadcrumb(
    color: Color,
    items: List<@Composable () -> Unit>,
    modifier: Modifier = Modifier
) = Row(modifier = modifier) {
    for ((index, item) in items.withIndex()) {
        item()
        if (index < items.lastIndex) CrumbSeparator(
            fontSize = 14.sp,
            color = if (index == items.lastIndex - 1) color else color.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun Breadcrumb(
    items: List<Crumb>,
    color: Color,
    modifier: Modifier = Modifier
) = Row(modifier = modifier) {
    for ((index, item) in items.withIndex()) {
        CrumbLabel(
            crumb = item,
            fontSize = 14.sp,
            color = color,
            dimmed = color.copy(alpha = 0.5f),
            current = index == items.lastIndex
        )
        if (index < items.lastIndex) CrumbSeparator(
            fontSize = 14.sp,
            color = if (index == items.lastIndex - 1) color else color.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun Breadcrumb(
    items: List<Crumb>,
    color: Color,
    menuColors: DropdownColors,
    sizes: Sizes,
    orientation: ScreenOrientation,
    modifier: Modifier = Modifier
) = SubcomposeLayout(modifier = modifier) { constraints ->
    val loose = Constraints()
    val fontSize = sizes.text(orientation).sm()
    val crumbs = items.mapIndexed { index, item ->
        subcompose(index) {
            CrumbLabel(
                crumb = item,
                fontSize = fontSize,
                color = color,
                dimmed = color,
                current = true
            )
        }.first().measure(loose).width
    }
    val separator = subcompose("separator") { CrumbSeparator(fontSize = fontSize, color = color) }
        .first()
        .measure(loose)
        .width
    val more = subcompose("more") {
        CrumbMenu(
            hidden = emptyList(),
            color = color,
            colors = menuColors,
            sizes = sizes,
            orientation = orientation
        )
    }.first().measure(loose).width
    val hidden = hiddenRange(
        crumbs = crumbs,
        separator = separator,
        more = more,
        max = constraints.maxWidth
    )
    val row = subcompose("row") {
        CollapsedCrumbs(
            items = items,
            hidden = hidden,
            color = color,
            menuColors = menuColors,
            sizes = sizes,
            orientation = orientation
        )
    }.first().measure(constraints.copy(minWidth = 0))
    layout(width = row.width, height = row.height) { row.place(x = 0, y = 0) }
}

private fun hiddenRange(crumbs: List<Int>, separator: Int, more: Int, max: Int): IntRange {
    val full = crumbs.sum() + separator * crumbs.lastIndex
    if (crumbs.size < 3 || full <= max) return IntRange.EMPTY
    for (lead in 2 downTo 1) for (end in lead until crumbs.lastIndex) {
        val hidden = lead..end
        val shown = crumbs.filterIndexed { index, _ -> index !in hidden }.sum()
        if (shown + more + separator * (crumbs.size - hidden.count()) <= max) return hidden
    }
    return 1 until crumbs.lastIndex
}