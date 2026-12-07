package majestic.tokens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import composex.screen.orientation.Landscape
import composex.screen.orientation.ScreenOrientation
import majestic.Dark
import majestic.Nature

class Token {
    private val text by lazy { Text() }
    private val spacing by lazy { Spacing() }
    private val radius by lazy { Radius() }
    private val icon by lazy { IconSize() }
    private val alpha by lazy { Alpha() }
    private val palette by lazy { Palette() }

    fun text() = text

    fun spacing() = spacing

    fun radius() = radius

    fun icon() = icon

    fun alpha() = alpha

    fun palette() = palette

    class Text {
        fun xSmall(orientation: ScreenOrientation) = orientation.pick(12.sp, 12.sp)

        fun small(orientation: ScreenOrientation) = orientation.pick(14.sp, 12.sp)

        fun medium(orientation: ScreenOrientation) = orientation.pick(16.sp, 14.sp)

        fun large(orientation: ScreenOrientation) = orientation.pick(18.sp, 16.sp)

        fun xLarge(orientation: ScreenOrientation) = orientation.pick(20.sp, 18.sp)

        fun xxLarge(orientation: ScreenOrientation) = orientation.pick(24.sp, 20.sp)
    }

    class Spacing {
        fun hairline(orientation: ScreenOrientation) = orientation.pick(1.dp, 1.dp)

        fun xxSmall(orientation: ScreenOrientation) = orientation.pick(2.dp, 2.dp)

        fun xSmall(orientation: ScreenOrientation) = orientation.pick(4.dp, 4.dp)

        fun small(orientation: ScreenOrientation) = orientation.pick(8.dp, 8.dp)

        fun medium(orientation: ScreenOrientation) = orientation.pick(12.dp, 12.dp)

        fun large(orientation: ScreenOrientation) = orientation.pick(16.dp, 16.dp)

        fun xLarge(orientation: ScreenOrientation) = orientation.pick(20.dp, 20.dp)

        fun xxLarge(orientation: ScreenOrientation) = orientation.pick(24.dp, 24.dp)

        fun xxxLarge(orientation: ScreenOrientation) = orientation.pick(32.dp, 32.dp)

        fun page(orientation: ScreenOrientation) = orientation.pick(32.dp, 16.dp)
    }

    class Radius {
        fun small(orientation: ScreenOrientation) = orientation.pick(4.dp, 4.dp)

        fun medium(orientation: ScreenOrientation) = orientation.pick(8.dp, 8.dp)

        fun large(orientation: ScreenOrientation) = orientation.pick(12.dp, 12.dp)

        fun xLarge(orientation: ScreenOrientation) = orientation.pick(16.dp, 16.dp)

        fun xxLarge(orientation: ScreenOrientation) = orientation.pick(20.dp, 20.dp)

        fun xxxLarge(orientation: ScreenOrientation) = orientation.pick(24.dp, 24.dp)
    }

    class IconSize {
        fun xSmall(orientation: ScreenOrientation) = orientation.pick(12.dp, 12.dp)

        fun small(orientation: ScreenOrientation) = orientation.pick(16.dp, 16.dp)

        fun medium(orientation: ScreenOrientation) = orientation.pick(20.dp, 20.dp)

        fun large(orientation: ScreenOrientation) = orientation.pick(24.dp, 24.dp)

        fun xLarge(orientation: ScreenOrientation) = orientation.pick(28.dp, 28.dp)

        fun xxLarge(orientation: ScreenOrientation) = orientation.pick(32.dp, 32.dp)
    }

    class Alpha {
        fun faint() = 0.05f

        fun subtle() = 0.1f

        fun light() = 0.2f

        fun soft() = 0.3f

        fun muted() = 0.4f

        fun half() = 0.5f

        fun medium() = 0.6f

        fun strong() = 0.8f

        fun opaque() = 1.0f
    }

    class Palette {
        fun amber(theme: Nature) = theme.pick(light = Color(0xFFD17D00), dark = Color(0xFFFF9800))

        fun blue(theme: Nature) = theme.pick(light = Color(0xFF2F94E7), dark = Color(0xFF3899E8))

        fun bronze(theme: Nature) = theme.pick(light = Color(0xFFC38326), dark = Color(0xFFD48E29))

        fun brown(theme: Nature) = theme.pick(light = Color(0xFF8D6E63), dark = Color(0xFF8D6E63))

        fun cyan(theme: Nature) = theme.pick(light = Color(0xFF1E9FAF), dark = Color(0xFF26C6DA))

        fun darkTeal(theme: Nature) = theme.pick(light = Color(0xFF25A296), dark = Color(0xFF26A69A))

        fun gold(theme: Nature) = theme.pick(light = Color(0xFFAB8B25), dark = Color(0xFFD6B242))

        fun green(theme: Nature) = theme.pick(light = Color(0xFF48A14C), dark = Color(0xFF66BB6A))

        fun indigo(theme: Nature) = theme.pick(light = Color(0xFF5C6BC0), dark = Color(0xFF5C6BC0))

        fun leaf(theme: Nature) = theme.pick(light = Color(0xFF36A54F), dark = Color(0xFF46C362))

        fun lightBlue(theme: Nature) = theme.pick(light = Color(0xFF2095F3), dark = Color(0xFF42A5F5))

        fun lightGreen(theme: Nature) = theme.pick(light = Color(0xFF49A44D), dark = Color(0xFF81C784))

        fun orange(theme: Nature) = theme.pick(light = Color(0xFFCE7B00), dark = Color(0xFFFFA726))

        fun pink(theme: Nature) = theme.pick(light = Color(0xFFEC407A), dark = Color(0xFFEC407A))

        fun purple(theme: Nature) = theme.pick(light = Color(0xFF9575CD), dark = Color(0xFF9575CD))

        fun red(theme: Nature) = theme.pick(light = Color(0xFFEF5350), dark = Color(0xFFEF5350))

        fun sky(theme: Nature) = theme.pick(light = Color(0xFF069BD6), dark = Color(0xFF30C0F9))

        fun slate(theme: Nature) = theme.pick(light = Color(0xFF78909C), dark = Color(0xFF78909C))

        fun teal(theme: Nature) = theme.pick(light = Color(0xFF419E95), dark = Color(0xFF4DB6AC))
    }
}

private fun <R> ScreenOrientation.pick(landscape: R, portrait: R) = if (this is Landscape) landscape
else portrait

private fun <R> Nature.pick(light: R, dark: R) = if (this is Dark) dark else light