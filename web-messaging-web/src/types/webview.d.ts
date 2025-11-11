declare global {
  interface Window {
    android?: {
      postMessage(message: String): void;
      [key: string]: any;
    };
  }
}

export {}; 
