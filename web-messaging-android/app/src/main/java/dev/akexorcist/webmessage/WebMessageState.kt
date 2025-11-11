package dev.akexorcist.webmessage

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class WebMessageData(
    val message: String,
)

class WebMessageState {
    private val mutex = Mutex()

    private val _currentData = mutableStateOf<WebMessageData?>(null)
    val currentData: State<WebMessageData?> get() = _currentData

    suspend fun sendMessage(message: String) {
        mutex.withLock {
            _currentData.value = WebMessageData(message)
        }
    }

    internal fun clearMessage() {
        _currentData.value = null
    }
}

@Composable
fun rememberWebMessageState(): WebMessageState {
    return remember { WebMessageState() }
}
