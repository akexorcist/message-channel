package dev.akexorcist.webmessage

import android.annotation.SuppressLint
import android.net.Uri
import android.util.Log
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri
import androidx.webkit.WebMessageCompat
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature

private const val TAG = "WebMessageWebView"

sealed interface WebMessageErrorReason {
    data class UnavailableMessage(
        val source: Uri,
    ) : WebMessageErrorReason

    data class UnsupportedFeature(
        val feature: String
    ) : WebMessageErrorReason

    data object UnavailableUrl : WebMessageErrorReason
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebMessageWebView(
    modifier: Modifier = Modifier,
    state: WebMessageState,
    configWebView: WebView.() -> Unit = {},
    allowedOriginRules: Set<String> = setOf("*"),
    jsObjectName: String = "android",
    onMessageReceived: (String) -> Unit,
    onError: (WebMessageErrorReason) -> Unit,
) {
    val context = LocalContext.current
    var currentUrl: String? by remember { mutableStateOf(null) }

    val webView = remember {
        val webView = WebView(context)
        configWebView(webView)
        if (WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER)) {
            WebViewCompat.addWebMessageListener(
                webView,
                jsObjectName,
                allowedOriginRules,
            ) { _, message, sourceOrigin, _, _ ->
                val data = message.data
                    ?: run {
                        Log.w(TAG, "Unavailable message")
                        onError(WebMessageErrorReason.UnavailableMessage(sourceOrigin))
                        return@addWebMessageListener
                    }
                onMessageReceived(data)
            }
        } else {
            Log.w(TAG, "WEB_MESSAGE_LISTENER is not supported")
            onError(WebMessageErrorReason.UnsupportedFeature(WebViewFeature.WEB_MESSAGE_LISTENER))
        }


        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                url ?: return
                currentUrl = url
            }
        }

        webView.webChromeClient = WebChromeClient()
        webView.loadUrl("http://192.168.86.212:3000/")
        webView
    }

    LaunchedEffect(state.currentData.value) {
        val message = state.currentData.value?.message ?: return@LaunchedEffect
        val origin = currentUrl?.toUri() ?: run {
            onError(WebMessageErrorReason.UnavailableUrl)
            return@LaunchedEffect
        }
        val webMessage = WebMessageCompat(message)
        if (WebViewFeature.isFeatureSupported(WebViewFeature.POST_WEB_MESSAGE)) {
            WebViewCompat.postWebMessage(webView, webMessage, origin)
        } else {
            Log.w(TAG, "POST_WEB_MESSAGE is not supported")
            onError(WebMessageErrorReason.UnsupportedFeature(WebViewFeature.POST_WEB_MESSAGE))
            return@LaunchedEffect
        }
        state.clearMessage()
    }

    AndroidView(
        modifier = modifier,
        factory = { webView }
    )
}
