package majestic.tooling

import androidx.compose.foundation.Indication
import androidx.compose.foundation.clickable
import androidx.compose.ui.Modifier
import majestic.NoRippleInteractionSource

fun Modifier.onClick(callback: () -> Unit) = clickable(
    interactionSource = NoRippleInteractionSource,
    indication = null,
    enabled = true,
    onClick = callback
)

fun Modifier.onClick(indication: Indication? = null, enabled: Boolean = true, callback: () -> Unit) = clickable(
    interactionSource = NoRippleInteractionSource,
    indication = indication,
    enabled = enabled,
    onClick = callback
)

fun Modifier.onCondition(condition: Boolean, modification: Modifier.() -> Modifier): Modifier {
    return then(if(condition) Modifier.modification() else Modifier)
}