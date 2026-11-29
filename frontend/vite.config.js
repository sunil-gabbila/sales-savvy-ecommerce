import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

export default defineConfig({
  plugins: [react()],
  server: {
    port: 5174,
    strictPort: true,
    proxy: {
      '/api': {
        target: 'http://localhost:9090',
        changeOrigin: true,
      },
      '/admin/user': {
        target: 'http://localhost:9090',
        changeOrigin: true,
      },
      '/admin/products': {
        target: 'http://localhost:9090',
        changeOrigin: true,
      },
      '/admin/business': {
        target: 'http://localhost:9090',
        changeOrigin: true,
      },
    },
  },
})