/// <reference types="vite/client" />
interface ImportMetaEnv {
    readonly VITE_API_URL: string;
    readonly VITE_TOKEN_PREFIX: string;
    readonly VITE_IMAGE_ADDRESS: string;
    readonly VITE_PUBLIC_KEY: string;
    // 更多环境变量...
  }
  
  interface ImportMeta {
    readonly env: ImportMetaEnv
  }