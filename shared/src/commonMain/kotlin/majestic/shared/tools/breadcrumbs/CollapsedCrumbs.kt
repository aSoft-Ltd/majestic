package majestic.shared.tools.breadcrumbs

import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import composex.screen.orientation.ScreenOrientation
import majestic.dropdown.DropdownColors
import majestic.tokens.Token

@Composable
internal fun CollapsedCrumbs(
    onClick: (Crumb) -> Unit,
    items: List<Crumb>,
    hidden: Int,
    color: Color,
    menuColors: DropdownColors,
    token: Token,
    orientation: ScreenOrientation,
    modifier: Modifier = Modifier
) = Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
    val fontSize = token.text().small(orientation)
    val dimmed = color.copy(alpha = token.alpha().half())
    for ((index, item) in items.withIndex()) {
        if (index in 2..hidden) continue
        when {
            index == 1 && hidden > 0 -> CrumbMenu(
                onClick = onClick,
                hidden = items.subList(1, hidden + 1),
                color = color,
                colors = menuColors,
                token = token,
                orientation = orientation
            )

            else -> CrumbLabel(
                onClick = onClick,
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