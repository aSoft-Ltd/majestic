package majestic.shared.tools

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope

@Composable
fun rememberCallback(block: () -> Unit): () -> Unit {
    return remember(Unit) { block }
}

@Composable
fun <R> rememberCallback(key: Any, block: () -> R): () -> R {
    return remember(key) { block }
}

@Composable
fun rememberCallback(key1: Any, key2: Any, block: () -> Unit): () -> Unit {
    return remember(key1, key2) { block }
}

val DebugHandler = CoroutineExceptionHandler { context, throwable ->
    throwable.printStackTrace()
}