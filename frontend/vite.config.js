import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

const FRONTEND_PORT = Number(process.env.VITE_PORT || 5174)
const BACKEND_URL = process.env.VITE_API_PROXY_TARGET || 'http://localhost:9090'

export default defineConfig({
  plugins: [react()],
  server: {
    port: FRONTEND_PORT,
    strictPort: true,
    proxy: {
      '/api': {
        target: BACKEND_URL,
        changeOrigin: true,
      },
      '/admin/user': {
        target: BACKEND_URL,
        changeOrigin: true,
      },
      '/admin/products': {
        target: BACKEND_URL,
        changeOrigin: true,
      },
      '/admin/business': {
        target: BACKEND_URL,
        changeOrigin: true,
      },
    },
  },
})