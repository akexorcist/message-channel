"use client";

import { useState, useEffect } from "react";

export default function WebMessagingDemo() {
  const [isAndroidWebViewAvailable, setAndroidWebViewAvailable] = useState(false);

  const [outgoingMessage, setOutgoingMessage] =
    useState("Hello from web");
  const [messages, setMessages] = useState<string[]>([]);

  const sendMessage = (message: String) => {
    if (window.android) {
      console.log("Send message to android");
      window.android.postMessage(message);
    }
  };

  useEffect(() => {
    // Determine WebView presence via window.android
    setAndroidWebViewAvailable(!!window.android);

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
    sendMessage(outgoingMessage);
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100 p-3">
      <div className="max-w-4xl mx-auto">
        {/* Header */}
        <div className="text-center mb-8">
          <h1 className="text-2xl md:text-4xl font-bold text-gray-900 mt-4 mb-2">
            Web Messaging Demo
          </h1>
          <p className="text-sm md:text-lg text-gray-600">
            Communication between web and Android WebView using Web Messaging API
          </p>
        </div>

        {/* Status Cards */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4 mb-4">
          <div className="bg-white rounded-xl shadow-lg p-4">
            <h3 className="text-base font-semibold text-gray-800 mb-2">
              Status
            </h3>
            <div className="space-y-3">
              <div className="flex items-center justify-between">
                <span className="text-gray-600">Android WebView</span>
                <span
                  className={`px-2 py-0.5 rounded-full text-xs font-medium ${
                    isAndroidWebViewAvailable
                      ? "bg-green-100 text-green-800"
                      : "bg-red-100 text-red-800"
                  }`}
                >
                  {isAndroidWebViewAvailable ? "Yes" : "No"}
                </span>
              </div>
            </div>
          </div>
        </div>

        {/* Custom Messages */}
        <div className="bg-white rounded-xl shadow-lg p-4 mb-4">
          <h3 className="text-base font-semibold text-gray-800 mb-3">
            Send message to Android
          </h3>
          <div className="flex gap-2">
            <input
              type="text"
              value={outgoingMessage}
              onChange={(e) => setOutgoingMessage(e.target.value)}
              className="flex-1 px-2 py-1.5 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent text-xs"
              placeholder="e.g., custom_event"
            />
            <button
              onClick={sendMessageToAndroid}
              className="bg-indigo-500 hover:bg-indigo-600 text-white px-3 py-1.5 rounded-lg transition-colors flex items-center justify-center"
              aria-label="Send message"
            >
              <svg
                xmlns="http://www.w3.org/2000/svg"
                viewBox="0 0 24 24"
                fill="currentColor"
                className="w-4 h-4"
              >
                <path d="M3.478 2.405a.75.75 0 00-.926.94l2.432 7.905H13.5a.75.75 0 010 1.5H4.984l-2.432 7.905a.75.75 0 00.926.94 60.519 60.519 0 0018.445-8.986.75.75 0 000-1.218A60.517 60.517 0 003.478 2.405z" />
              </svg>
            </button>
          </div>
        </div>

        {/* Message Log */}
        <div className="bg-white rounded-xl shadow-lg p-4 mb-4">
          <div className="flex items-center justify-between mb-3">
            <h3 className="text-base font-semibold text-gray-800">
              Message Log
            </h3>
            {messages.length > 0 && (
              <button
                onClick={() => setMessages([])}
                className="bg-indigo-500 hover:bg-indigo-600 text-white text-xs px-4 py-2 rounded-lg transition-colors"
              >
                Clear
              </button>
            )}
          </div>
          <div className="space-y-1 max-h-64 overflow-y-auto">
            {messages.length === 0 ? (
              <p className="text-gray-500 text-sm">
                No messages yet.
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
        </div>

        
      </div>
    </div>
  );
}


