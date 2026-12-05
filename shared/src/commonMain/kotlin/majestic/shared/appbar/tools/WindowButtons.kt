package majestic.shared.appbar.tools

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun WindowButtons(
    colors: AppBarColors,
    darwin: Boolean,
    onMinimize: () -> Unit = {},
    onMaximize: () -> Unit = {},
    onClose: () -> Unit = {},
    modifier: Modifier = Modifier,
) = when(darwin) {
    true -> MacOsActions(onMinimize, onMaximize, onClose, modifier)
    false -> WinLinuxActions(colors, onMinimize, onMaximize, onClose, modifier)
}