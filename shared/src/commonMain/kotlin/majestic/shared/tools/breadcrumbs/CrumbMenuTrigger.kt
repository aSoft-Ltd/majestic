package majestic.shared.tools.breadcrumbs

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import composex.screen.orientation.ScreenOrientation
import majestic.icons.Res
import majestic.icons.ic_more_horizontal
import majestic.tokens.Token
import majestic.tooling.onClick
import org.jetbrains.compose.resources.vectorResource

@Composable
internal fun CrumbMenuTrigger(
    onToggle: () -> Unit,
    expanded: Boolean,
    color: Color,
    token: Token,
    orientation: ScreenOrientation
) {
    val interaction = remember { MutableInteractionSource() }
    val active = expanded || interaction.collectIsHoveredAsState().value
    val progress by animateFloatAsState(
        targetValue = if (active) 1f else 0f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing)
    )
    Icon(
        imageVector = vectorResource(Res.drawable.ic_more_horizontal),
        contentDescription = null,
        tint = color.copy(alpha = token.alpha().half() * (1 + progress)),
        modifier = Modifier
            .hoverable(interaction)
            .pointerHoverIcon(PointerIcon.Hand)
            .onClick(onToggle)
            .background(
                color = color.copy(alpha = token.alpha().subtle() * progress),
                shape = RoundedCornerShape(token.radius().small(orientation))
            )
            .padding(
                horizontal = token.spacing().xSmall(orientation),
                vertical = token.spacing().xxSmall(orientation)
            )
            .size(token.icon().small(orientation))
    )
}