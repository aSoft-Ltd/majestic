package majestic

import androidx.compose.ui.graphics.Color

class Palette internal constructor(private val dark: Boolean) {
    fun amber() = pick(light = Color(0xFFD17D00), dark = Color(0xFFFF9800))

    fun blue() = pick(light = Color(0xFF2F94E7), dark = Color(0xFF3899E8))

    fun bronze() = pick(light = Color(0xFFC38326), dark = Color(0xFFD48E29))

    fun brown() = pick(light = Color(0xFF8D6E63), dark = Color(0xFF8D6E63))

    fun cyan() = pick(light = Color(0xFF1E9FAF), dark = Color(0xFF26C6DA))

    fun darkTeal() = pick(light = Color(0xFF25A296), dark = Color(0xFF26A69A))

    fun gold() = pick(light = Color(0xFFAB8B25), dark = Color(0xFFD6B242))

    fun green() = pick(light = Color(0xFF48A14C), dark = Color(0xFF66BB6A))

    fun indigo() = pick(light = Color(0xFF5C6BC0), dark = Color(0xFF5C6BC0))

    fun leaf() = pick(light = Color(0xFF36A54F), dark = Color(0xFF46C362))

    fun lightBlue() = pick(light = Color(0xFF2095F3), dark = Color(0xFF42A5F5))

    fun lightGreen() = pick(light = Color(0xFF49A44D), dark = Color(0xFF81C784))

    fun orange() = pick(light = Color(0xFFCE7B00), dark = Color(0xFFFFA726))

    fun pink() = pick(light = Color(0xFFEC407A), dark = Color(0xFFEC407A))

    fun purple() = pick(light = Color(0xFF9575CD), dark = Color(0xFF9575CD))

    fun red() = pick(light = Color(0xFFEF5350), dark = Color(0xFFEF5350))

    fun sky() = pick(light = Color(0xFF069BD6), dark = Color(0xFF30C0F9))

    fun slate() = pick(light = Color(0xFF78909C), dark = Color(0xFF78909C))

    fun teal() = pick(light = Color(0xFF419E95), dark = Color(0xFF4DB6AC))

    private fun pick(light: Color, dark: Color) = if (this.dark) dark else light
}

internal val LightPalette = Palette(dark = false)

internal val DarkPalette = Palette(dark = true)