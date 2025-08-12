"use client";

import { useState, useEffect } from "react";
import { useMessageChannel } from "@/hooks/useMessageChannel";

export default function MessageChannelDemo() {
  const { isWebView } = useMessageChannel();

  const [customMessageType, setCustomMessageType] =
    useState("Hello from Next.js");
  const [messages, setMessages] = useState<string[]>([]);

  const sendMessage = (message: String) => {
    if (window.android) {
      console.log("Send message to android");
      window.android.postMessage(JSON.stringify(message));
    }
  };

  useEffect(() => {
    const onIncomingMessage = (event: MessageEvent) => {
      console.log(`Incoming message: ${event.data}`);
      
      // Get current timestamp in hh:mm:ss format
      const now = new Date();
      const timestamp = now.toLocaleTimeString('en-US', { 
        hour12: false, 
        hour: '2-digit', 
        minute: '2-digit', 
        second: '2-digit' 
      });
      
      // Add timestamp to the message
      const messageWithTimestamp = `[${timestamp}] ${event.data}`;
      
      setMessages((prevMessages) => [...prevMessages, messageWithTimestamp]);
    };

    window.addEventListener("message", onIncomingMessage, false);
    return () => {
      window.removeEventListener("message", onIncomingMessage);
    };
  }, []);

  const sendMessageToAndroid = () => {
    sendMessage(customMessageType);
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100 p-4">
      <div className="max-w-4xl mx-auto">
        {/* Header */}
        <div className="text-center mb-8">
          <h1 className="text-4xl font-bold text-gray-900 mb-4">
            WebView Message Channel Demo
          </h1>
          <p className="text-lg text-gray-600">
            Test communication between your web app and mobile WebView
          </p>
        </div>

        {/* Status Cards */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8">
          <div className="bg-white rounded-xl shadow-lg p-6">
            <h3 className="text-lg font-semibold text-gray-800 mb-4">
              Web Browser Status
            </h3>
            <div className="space-y-3">
              <div className="flex items-center justify-between">
                <span className="text-gray-600">WebView</span>
                <span
                  className={`px-3 py-1 rounded-full text-sm font-medium ${
                    isWebView
                      ? "bg-green-100 text-green-800"
                      : "bg-red-100 text-red-800"
                  }`}
                >
                  {isWebView ? "Yes" : "No"}
                </span>
              </div>
            </div>
          </div>
        </div>

        {/* Custom Messages */}
        <div className="bg-white rounded-xl shadow-lg p-6 mb-8">
          <h3 className="text-lg font-semibold text-gray-800 mb-4">
            Custom Messages
          </h3>
          <div className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-2">
                  Message Type
                </label>
                <input
                  type="text"
                  value={customMessageType}
                  onChange={(e) => setCustomMessageType(e.target.value)}
                  className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                  placeholder="e.g., custom_event"
                />
              </div>
            </div>
            <div className="flex flex-wrap gap-3">
              <button
                onClick={sendMessageToAndroid}
                className="bg-indigo-500 hover:bg-indigo-600 text-white px-6 py-2 rounded-lg transition-colors"
              >
                Send message
              </button>
            </div>
          </div>
        </div>

        {/* Message Log */}
        <div className="bg-white rounded-xl shadow-lg p-6 mb-8">
          <h3 className="text-lg font-semibold text-gray-800 mb-4">
            Message Log
          </h3>
          <div className="space-y-2 max-h-64 overflow-y-auto">
            {messages.length === 0 ? (
              <p className="text-gray-500 text-sm">
                No messages yet. Send a message to see the log.
              </p>
            ) : (
              messages.map((message, index) => (
                <div
                  key={index}
                  className="p-2 bg-gray-50 rounded text-xs font-mono"
                >
                  {message}
                </div>
              ))
            )}
          </div>
          {messages.length > 0 && (
            <button
              onClick={() => setMessages([])}
              className="mt-3 text-sm text-gray-500 hover:text-gray-700 underline"
            >
              Clear Log
            </button>
          )}
        </div>

        {/* Instructions */}
        <div className="bg-blue-50 border border-blue-200 rounded-xl p-6">
          <h3 className="text-lg font-semibold text-blue-800 mb-4">
            📱 Mobile App Integration
          </h3>
          <div className="text-blue-700 space-y-2 text-sm">
            <p>
              <strong>iOS (WKWebView):</strong> Implement message handler for
              'nativeApp'
            </p>
            <p>
              <strong>Android (WebView):</strong> Implement JavaScript interface
              'Android'
            </p>
            <p>
              <strong>React Native:</strong> Use ReactNativeWebView component
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}
