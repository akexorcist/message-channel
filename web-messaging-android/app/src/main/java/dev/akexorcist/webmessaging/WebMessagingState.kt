package dev.akexorcist.webmessaging

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class WebMessagingData(
    val message: String,
)

class WebMessagingState {
    private val mutex = Mutex()

    private val _currentData = mutableStateOf<WebMessagingData?>(null)
    val currentData: State<WebMessagingData?> get() = _currentData

    suspend fun sendMessage(message: String) {
        mutex.withLock {
            _currentData.value = WebMessagingData(message)
        }
    }

    internal fun clearMessage() {
        _currentData.value = null
    }
}

@Composable
fun rememberWebMessagingState(): WebMessagingState {
    return remember { WebMessagingState() }
}
