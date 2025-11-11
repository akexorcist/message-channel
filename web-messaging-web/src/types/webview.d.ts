declare global {
  interface Window {
    android?: {
      postMessage(message: String): void;
    };
  }
}

export {}; 
