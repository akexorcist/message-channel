// WebView global interfaces for different platforms

declare global {
  interface Window {
    // React Native WebView
    ReactNativeWebView?: {
      postMessage(message: string): void;
    };

    // iOS WKWebView
    webkit?: {
      messageHandlers: {
        nativeApp?: {
          postMessage(message: any): void;
        };
        [key: string]: {
          postMessage(message: any): void;
        };
      };
    };

    // Android WebView
    Android?: {
      postMessage(message: string): void;
      [key: string]: any;
    };

    // Android WebView (lowercase for compatibility)
    android?: {
      postMessage(message: string): void;
      [key: string]: any;
    };

    // Generic WebView interface
    WebViewInterface?: {
      postMessage(message: any): void;
      [key: string]: any;
    };
  }
}

export {}; 