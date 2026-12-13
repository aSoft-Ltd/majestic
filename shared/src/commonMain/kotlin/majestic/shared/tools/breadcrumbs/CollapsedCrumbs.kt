package majestic.shared.tools.breadcrumbs

import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import composex.screen.orientation.ScreenOrientation
import majestic.dropdown.DropdownColors
import majestic.sizes.Sizes

@Composable
internal fun CollapsedCrumbs(
    items: List<Crumb>,
    hidden: IntRange,
    color: Color,
    menuColors: DropdownColors,
    sizes: Sizes,
    orientation: ScreenOrientation,
    modifier: Modifier = Modifier
) = Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
    val fontSize = sizes.text(orientation).sm()
    val dimmed = color.copy(alpha = sizes.alpha().lg())
    for ((index, item) in items.withIndex()) {
        if (index in hidden && index > hidden.first) continue
        when {
            index in hidden -> CrumbMenu(
                hidden = items.slice(hidden),
                color = color,
                colors = menuColors,
                sizes = sizes,
                orientation = orientation
            )

            else -> CrumbLabel(
                crumb = item,
                fontSize = fontSize,
                color = color,
                dimmed = dimmed,
                current = index == items.lastIndex
            )
        }
        if (index < items.lastIndex) CrumbSeparator(
            fontSize = fontSize,
            color = if (index == items.lastIndex - 1) color else dimmed
        )
    }
}