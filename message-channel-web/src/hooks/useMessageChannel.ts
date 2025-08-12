import { useEffect, useState } from 'react';

export interface UseMessageChannelReturn {
  isWebView: boolean;
}

export function useMessageChannel(): UseMessageChannelReturn {
  const [isWebView, setIsWebView] = useState(false);

  useEffect(() => {
    const checkWebView = () => {
      const userAgent = navigator.userAgent.toLowerCase();
      const isIOSWebView = /webkit.*mobile.*safari/i.test(userAgent) && 
                          !/chrome/i.test(userAgent) && 
                          !/safari/i.test(userAgent);
      const isAndroidWebView = /android/i.test(userAgent) && 
                              /wv/i.test(userAgent);
      const isReactNativeWebView = /react-native/i.test(userAgent);
      
      const webView = isIOSWebView || isAndroidWebView || isReactNativeWebView;
      setIsWebView(webView);
    };

    checkWebView();
  }, []);

  return {
    isWebView,
  };
}
