package majestic.shared.tools.breadcrumbs

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
internal fun CrumbSeparator(
    fontSize: TextUnit,
    color: Color
) = Text(
    text = " / ",
    fontSize = fontSize,
    lineHeight = 1.sp,
    maxLines = 1,
    color = color
)