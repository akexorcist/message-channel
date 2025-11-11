package dev.akexorcist.webmessaging

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.webkit.WebView.setWebContentsDebuggingEnabled
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.akexorcist.webmessaging.ui.theme.WebMessagingTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WebMessagingTheme {
                MainRoute()
            }
        }
    }
}

@Composable
fun MainRoute() {
    val webMessagingState = rememberWebMessagingState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var message by remember { mutableStateOf("Hello from Android") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TextField(
                    modifier = Modifier.weight(1f),
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Send message to web") }
                )
                IconButton(onClick = {
                    coroutineScope.launch {
                        webMessagingState.sendMessage(message)
                    }
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send event to web"
                    )
                }
            }
        }
    ) { paddingValues ->
        MainScreen(
            modifier = Modifier.padding(paddingValues),
            state = webMessagingState,
            onMessageReceived = { receivedMessage ->
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(
                        message = "Message from web: $receivedMessage",
                        actionLabel = "OK"
                    )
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
    state: WebMessagingState,
    onMessageReceived: (String) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        WebMessagingWebView(
            modifier = Modifier
                .fillMaxSize()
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
    }
}
