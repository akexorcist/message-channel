package dev.akexorcist.messagechannel

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.webkit.WebView.setWebContentsDebuggingEnabled
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.akexorcist.messagechannel.ui.theme.MessageChannelTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MessageChannelTheme {
                MainRoute()
            }
        }
    }
}

@Composable
fun MainRoute() {
    val messageChannelState = rememberMessageChannelState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var message by remember { mutableStateOf("Hello from Android") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        MainScreen(
            modifier = Modifier.padding(paddingValues),
            state = messageChannelState,
            message = message,
            onMessageChange = { message = it },
            onSendMessageClick = {
                coroutineScope.launch {
                    messageChannelState.sendMessage(message)
                }
            },
            onMessageReceived = { receivedMessage ->
                coroutineScope.launch {
                    snackbarHostState.showSnackbar("Message from web: $receivedMessage")
                }
            },
        )
    }
}

private const val TAG = "MainScreen"

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    state: MessageChannelState,
    message: String,
    onMessageChange: (String) -> Unit,
    onSendMessageClick: () -> Unit,
    onMessageReceived: (String) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        MessageChannelWebView(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(8.dp))
                .border(
                    width = 1.dp,
                    color = Color.LightGray,
                    RoundedCornerShape(8.dp),
                ),
            state = state,
            configWebView = {
                with(settings) {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    setWebContentsDebuggingEnabled(true)
                }
            },
            onMessageReceived = onMessageReceived,
            onError = { reason ->
                Log.e(TAG, "Error: $reason")
            },
        )
        Spacer(Modifier.height(16.dp))
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = message,
            onValueChange = onMessageChange,
            label = { Text(message) }
        )
        Spacer(Modifier.height(8.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onSendMessageClick,
        ) {
            Text("Send event to web")
        }
    }
}
