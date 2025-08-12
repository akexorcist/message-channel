package dev.akexorcist.messagechannel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class MessageChannelData(
    val message: String,
)

class MessageChannelState {
    private val mutex = Mutex()

    private val _currentData = mutableStateOf<MessageChannelData?>(null)
    val currentData: State<MessageChannelData?> get() = _currentData

    suspend fun sendMessage(message: String) {
        mutex.withLock {
            _currentData.value = MessageChannelData(message)
        }
    }

    internal fun clearMessage() {
        _currentData.value = null
    }
}

@Composable
fun rememberMessageChannelState(): MessageChannelState {
    return remember { MessageChannelState() }
}
