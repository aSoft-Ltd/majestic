package majestic.sizes

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import composex.screen.orientation.Landscape
import composex.screen.orientation.ScreenOrientation

class Sizes {
    fun text(orientation: ScreenOrientation) = Text(orientation)

    fun gap(orientation: ScreenOrientation) = Gap(orientation)

    fun radius(orientation: ScreenOrientation) = Radius(orientation)

    fun icon(orientation: ScreenOrientation) = IconSize(orientation)

    fun alpha() = Alpha

    class Text(private val orientation: ScreenOrientation) {
        fun xs(factor: Float = 1f) = orientation.pick(12.sp, 12.sp) * factor

        fun sm(factor: Float = 1f) = orientation.pick(14.sp, 12.sp) * factor

        fun md(factor: Float = 1f) = orientation.pick(16.sp, 14.sp) * factor

        fun lg(factor: Float = 1f) = orientation.pick(18.sp, 16.sp) * factor

        fun xl(factor: Float = 1f) = orientation.pick(20.sp, 18.sp) * factor

        fun xxl(factor: Float = 1f) = orientation.pick(24.sp, 20.sp) * factor
    }

    class Gap(private val orientation: ScreenOrientation) {
        fun hairline(factor: Float = 1f) = orientation.pick(1.dp, 1.dp) * factor

        fun xxs(factor: Float = 1f) = orientation.pick(2.dp, 2.dp) * factor

        fun xs(factor: Float = 1f) = orientation.pick(4.dp, 4.dp) * factor

        fun sm(factor: Float = 1f) = orientation.pick(8.dp, 8.dp) * factor

        fun md(factor: Float = 1f) = orientation.pick(12.dp, 12.dp) * factor

        fun lg(factor: Float = 1f) = orientation.pick(16.dp, 16.dp) * factor

        fun xl(factor: Float = 1f) = orientation.pick(20.dp, 20.dp) * factor

        fun xxl(factor: Float = 1f) = orientation.pick(24.dp, 24.dp) * factor

        fun xxxl(factor: Float = 1f) = orientation.pick(32.dp, 32.dp) * factor

        fun page(factor: Float = 1f) = orientation.pick(32.dp, 16.dp) * factor

        fun section(factor: Float = 1f) = orientation.pick(20.dp, 12.dp) * factor

        fun card(factor: Float = 1f) = orientation.pick(16.dp, 8.dp) * factor
    }

    class Radius(private val orientation: ScreenOrientation) {
        fun sm(factor: Float = 1f) = orientation.pick(4.dp, 4.dp) * factor

        fun md(factor: Float = 1f) = orientation.pick(8.dp, 8.dp) * factor

        fun lg(factor: Float = 1f) = orientation.pick(12.dp, 12.dp) * factor

        fun xl(factor: Float = 1f) = orientation.pick(16.dp, 16.dp) * factor

        fun xxl(factor: Float = 1f) = orientation.pick(20.dp, 20.dp) * factor

        fun xxxl(factor: Float = 1f) = orientation.pick(24.dp, 24.dp) * factor

        fun card(factor: Float = 1f) = orientation.pick(16.dp, 8.dp) * factor
    }

    class IconSize(private val orientation: ScreenOrientation) {
        fun xs(factor: Float = 1f) = orientation.pick(12.dp, 12.dp) * factor

        fun sm(factor: Float = 1f) = orientation.pick(16.dp, 16.dp) * factor

        fun md(factor: Float = 1f) = orientation.pick(20.dp, 20.dp) * factor

        fun lg(factor: Float = 1f) = orientation.pick(24.dp, 24.dp) * factor

        fun xl(factor: Float = 1f) = orientation.pick(28.dp, 28.dp) * factor

        fun xxl(factor: Float = 1f) = orientation.pick(32.dp, 32.dp) * factor

        fun card(factor: Float = 1f) = orientation.pick(20.dp, 16.dp) * factor
    }

    object Alpha {
        fun xxxs(factor: Float = 1f) = 0.05f * factor

        fun xxs(factor: Float = 1f) = 0.1f * factor

        fun xs(factor: Float = 1f) = 0.2f * factor

        fun sm(factor: Float = 1f) = 0.3f * factor

        fun md(factor: Float = 1f) = 0.4f * factor

        fun lg(factor: Float = 1f) = 0.5f * factor

        fun xl(factor: Float = 1f) = 0.6f * factor

        fun xxl(factor: Float = 1f) = 0.8f * factor

        fun full(factor: Float = 1f) = 1.0f * factor
    }
}

private fun <R> ScreenOrientation.pick(landscape: R, portrait: R) = if (this is Landscape) landscape
else portrait