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
import majestic.tokens.Token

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
    color: Color,
    items: List<Crumb>,
    onClick: (Crumb) -> Unit,
    modifier: Modifier = Modifier
) = Breadcrumb(
    color = color,
    items = items.mapIndexed { index, item ->
        {
            CrumbLabel(
                onClick = onClick,
                crumb = item,
                fontSize = 14.sp,
                color = color,
                dimmed = color.copy(alpha = 0.5f),
                current = index == items.lastIndex
            )
        }
    },
    modifier = modifier
)

@Composable
fun Breadcrumb(
    onClick: (Crumb) -> Unit,
    items: List<Crumb>,
    color: Color,
    menuColors: DropdownColors,
    token: Token,
    orientation: ScreenOrientation,
    modifier: Modifier = Modifier
) = SubcomposeLayout(modifier = modifier) { constraints ->
    val loose = Constraints()
    val fontSize = token.text().small(orientation)
    val crumbs = items.mapIndexed { index, item ->
        subcompose(index) {
            CrumbLabel(
                onClick = onClick,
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
            onClick = onClick,
            hidden = emptyList(),
            color = color,
            colors = menuColors,
            token = token,
            orientation = orientation
        )
    }.first().measure(loose).width
    val hidden = hiddenCount(
        crumbs = crumbs,
        separator = separator,
        more = more,
        max = constraints.maxWidth
    )
    val row = subcompose("row") {
        CollapsedCrumbs(
            onClick = onClick,
            items = items,
            hidden = hidden,
            color = color,
            menuColors = menuColors,
            token = token,
            orientation = orientation
        )
    }.first().measure(constraints.copy(minWidth = 0))
    layout(width = row.width, height = row.height) { row.place(x = 0, y = 0) }
}

private fun hiddenCount(crumbs: List<Int>, separator: Int, more: Int, max: Int): Int {
    if (crumbs.size < 3 || crumbs.sum() + separator * crumbs.lastIndex <= max) return 0
    for (hidden in 1 until crumbs.lastIndex) {
        val shown = crumbs.first() + crumbs.drop(hidden + 1).sum()
        if (shown + more + separator * (crumbs.size - hidden) <= max) return hidden
    }
    return crumbs.lastIndex - 1
}