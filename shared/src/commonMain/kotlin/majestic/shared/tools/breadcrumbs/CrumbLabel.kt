package majestic.shared.tools.breadcrumbs

import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import majestic.tooling.onClick

@Composable
internal fun CrumbLabel(
    crumb: Crumb,
    fontSize: TextUnit,
    color: Color,
    dimmed: Color,
    current: Boolean
) {
    val interaction = remember(crumb) { MutableInteractionSource() }
    val hovered by interaction.collectIsHoveredAsState()
    Text(
        text = crumb.label,
        fontSize = fontSize,
        lineHeight = 1.sp,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        color = if (current || hovered) color else dimmed,
        modifier = when (val onClick = crumb.onClick) {
            null -> Modifier
            else -> Modifier
                .hoverable(interaction)
                .pointerHoverIcon(PointerIcon.Hand)
                .onClick(onClick)
        }
    )
}