# Web Message Android

A modern Android application that demonstrates bidirectional communication between Android and web content using the Web Messaging API. Built with Jetpack Compose and modern Android development practices.

## How it works

The app consists of a single screen with a `WebView` and a text input field. You can type a message in the text field and send it to the web content loaded in the `WebView`. The web content can also send messages back to the Android app, which will be displayed in a snackbar.

### Key Components

*   **`WebMessagingWebView`**: A composable that wraps the Android `WebView` and provides a simple API for sending and receiving messages.
*   **`WebMessagingState`**: A state holder that manages the communication between the Android app and the `WebView`.
*   **`MainActivity`**: The main activity of the app, which sets up the UI and handles the user's interactions.

To change target URL, go to [WebMessagingWebView.kt](./app/src/main/java/dev/akexorcist/webmessaging/WebMessagingWebView.kt) to change the value in `TARGET_URL` (default is `http://10.0.2.2:3000`)

## How to run the project

1.  Clone the repository.
2.  Open the project in Android Studio.
3.  Run the `app` configuration.
