# Web Message Demo

A Next.js demo app for communication between web applications and Android's WebView using web message.

## How it works

The application uses the browser's `postMessage` API and WebView-specific interfaces to establish communication:

- **Web → Android**: The web page sends messages to the native Android app using `window.android.postMessage()`

- **Android → Web**: The web page receives messages from the native app via the standard `window.addEventListener("message")` event listener.

- **WebView Detection**: The app automatically detects if it's running inside a WebView by checking the user agent string.

## Core Code

The main implementation can be found in:

- **`/src/components/MessageChannelDemo.tsx`** - Main demo component with UI and message handling logic
- **`/src/hooks/useMessageChannel.ts`** - Custom hook for detecting WebView environment
- **`/src/types/webview.d.ts`** - TypeScript type definitions for WebView interfaces (Android, iOS, React Native)

## How to Run Locally

```bash
yarn install
yarn run next
```
