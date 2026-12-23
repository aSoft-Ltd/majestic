package majestic

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

class MutableInteractionSources {
    val cache = mutableMapOf<String, MutableInteractionSource>()
    fun get(key: String): MutableInteractionSource {
        return cache.getOrPut(key) { MutableInteractionSource() }
    }
}

@Composable
fun rememberInteractionSources(): MutableInteractionSources = remember {
    MutableInteractionSources()
}