package majestic.shared.tools

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.coroutines.CoroutineExceptionHandler

@Composable
fun <R> rememberCallback(block: () -> R): () -> R {
    return remember(Unit) { block }
}

@Composable
fun <R> rememberCallback(key: Any, block: () -> R): () -> R {
    return remember(key) { block }
}

@Composable
fun <R> rememberCallback(key1: Any, key2: Any, block: () -> R): () -> R {
    return remember(key1, key2) { block }
}

val DebugHandler = CoroutineExceptionHandler { context, throwable ->
    throwable.printStackTrace()
}