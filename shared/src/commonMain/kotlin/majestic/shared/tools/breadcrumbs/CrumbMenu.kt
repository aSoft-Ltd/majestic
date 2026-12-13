package majestic.shared.tools.breadcrumbs

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import composex.screen.orientation.ScreenOrientation
import majestic.dropdown.DropdownColors
import majestic.dropdown.DropdownItem
import majestic.dropdown.anchoredDropdown.AnchoredDropdown
import majestic.dropdown.anchoredDropdown.DropdownAlignment
import majestic.sizes.Sizes

@Composable
internal fun CrumbMenu(
    hidden: List<Crumb>,
    color: Color,
    colors: DropdownColors,
    sizes: Sizes,
    orientation: ScreenOrientation
) = AnchoredDropdown(
    onAction = { crumb -> crumb.onClick?.invoke() },
    items = hidden.map { DropdownItem(value = it, label = it.label) },
    colors = colors,
    popupAlignment = DropdownAlignment.Start
) { expanded, onToggle ->
    CrumbMenuTrigger(
        onToggle = onToggle,
        expanded = expanded,
        color = color,
        sizes = sizes,
        orientation = orientation
    )
}