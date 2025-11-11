# Web Message Android

A modern Android application that demonstrates bidirectional communication between Android and web content using the WebView WebMessage API. Built with Jetpack Compose and modern Android development practices.

## How it works

The app consists of a single screen with a `WebView` and a text input field. You can type a message in the text field and send it to the web content loaded in the `WebView`. The web content can also send messages back to the Android app, which will be displayed in a snackbar.

### Key Components

*   **`WebMessageWebView`**: A composable that wraps the Android `WebView` and provides a simple API for sending and receiving messages.
*   **`WebMessageState`**: A state holder that manages the communication between the Android app and the `WebView`.
*   **`MainActivity`**: The main activity of the app, which sets up the UI and handles the user's interactions.

## How to run the project

1.  Clone the repository.
2.  Open the project in Android Studio.
3.  Run the `app` configuration.
