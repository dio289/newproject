import { defineConfig } from 'vite';
import vue from '@vitejs/plugin-vue';
import path from 'node:path';
var proxyTarget = process.env.VITE_PROXY_TARGET || 'http://localhost:8080';
export default defineConfig({
    plugins: [vue()],
    resolve: {
        alias: {
            '@': path.resolve(__dirname, 'src')
        }
    },
    server: {
        port: 5173,
        proxy: {
            '/api': {
                target: proxyTarget,
                changeOrigin: true
            },
            '/uploads': {
                target: proxyTarget,
                changeOrigin: true
            }
        }
    }
});
