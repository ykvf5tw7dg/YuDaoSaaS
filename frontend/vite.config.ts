import {resolve} from 'path'
import {loadEnv} from 'vite'
import type {UserConfig, ConfigEnv} from 'vite'
import {createVitePlugins} from './build/vite'
import {include, exclude} from "./build/vite/optimize"
// 当前执行node命令时文件夹的地址(工作目录)
const root = process.cwd()

// 路径查找
function pathResolve(dir: string) {
  return resolve(root, '.', dir)
}

// https://vitejs.dev/config/
export default ({command, mode}: ConfigEnv): UserConfig => {
  let env = {} as any
  const isBuild = command === 'build'
  if (!isBuild) {
    env = loadEnv((process.argv[3] === '--mode' ? process.argv[4] : process.argv[3]), root)
  } else {
    env = loadEnv(mode, root)
  }
  
  // 调试日志
  console.log('=== Vite配置调试信息 ===')
  console.log('当前模式:', isBuild ? '生产构建' : '开发服务器')
  console.log('VITE_RECRUIT_API_BASE_URL:', env.VITE_RECRUIT_API_BASE_URL)
  console.log('VITE_BASE_URL:', env.VITE_BASE_URL)
  console.log('VITE_PORT:', env.VITE_PORT)
  console.log('========================')
  
  return {
    base: env.VITE_BASE_PATH,
    root: root,
    // 服务端渲染
    server: {
      port: env.VITE_PORT, // 端口号
      host: "0.0.0.0",
      open: env.VITE_OPEN === 'true',
      // 添加CORS头信息到所有响应
      headers: {
        'Access-Control-Allow-Origin': '*',
        'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS, PATCH',
        'Access-Control-Allow-Headers': 'Content-Type, Authorization, X-Requested-With, X-Token, Tenant-ID',
        'Access-Control-Allow-Credentials': 'true',
        'Access-Control-Max-Age': '86400'
      },
      // 本地跨域代理
      proxy: {
        '/admin-api': {
          target: env.VITE_BASE_URL,
          ws: false,
          changeOrigin: true,
          // 注意：Axios已经配置了base_url = VITE_BASE_URL + VITE_API_URL
          // 其中VITE_API_URL = '/admin-api'，所以这里不需要移除前缀
          rewrite: (path) => {
            return path;
          },
          // 简单直接的CORS配置
          headers: {
            'Access-Control-Allow-Origin': '*',
            'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS, PATCH',
            'Access-Control-Allow-Headers': 'Content-Type, Authorization, X-Requested-With, X-Token, Tenant-ID',
            'Access-Control-Allow-Credentials': 'true',
            'Access-Control-Max-Age': '86400'
          }
        },
        '/recruit-api': {
          target: env.VITE_BASE_URL,
          ws: false,
          changeOrigin: true,
          // 后端期望 /recruit 前缀，所以需要重写
          rewrite: (path) =>  path.replace(/^\/recruit-api/, '/admin-api/recruit'),
          // 简单直接的CORS配置
          headers: {
            'Access-Control-Allow-Origin': '*',
            'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS, PATCH',
            'Access-Control-Allow-Headers': 'Content-Type, Authorization, X-Requested-With, X-Token, Tenant-ID',
            'Access-Control-Allow-Credentials': 'true',
            'Access-Control-Max-Age': '86400'
          }
        },
        '/labor-api': {
          target: env.VITE_BASE_URL,
          ws: false,
          changeOrigin: true,
          // 后端期望 /recruit 前缀，所以需要重写
          rewrite: (path) =>  path.replace(/^\/labor-api/, '/admin-api/labor'),
          // 简单直接的CORS配置
          headers: {
            'Access-Control-Allow-Origin': '*',
            'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS, PATCH',
            'Access-Control-Allow-Headers': 'Content-Type, Authorization, X-Requested-With, X-Token, Tenant-ID',
            'Access-Control-Allow-Credentials': 'true',
            'Access-Control-Max-Age': '86400'
          }
        },
        '/assistant-api': {
          target: env.VITE_QA_API_BASE_URL,
          ws: false,
          changeOrigin: true,
          rewrite: (path) =>  path.replace(/^\/assistant-api/, '/admin-api/assistant'),
          // 简单直接的CORS配置
          headers: {
            'Access-Control-Allow-Origin': '*',
            'Access-Control-Allow-Methods': 'GET, POST, PUT, DELETE, OPTIONS, PATCH',
            'Access-Control-Allow-Headers': 'Content-Type, Authorization, X-Requested-With, X-Token, Tenant-ID',
            'Access-Control-Allow-Credentials': 'true',
            'Access-Control-Max-Age': '86400'
          }
        },
        // WebSocket 代理配置
        '/infra/ws': {
          target: env.VITE_BASE_URL.replace(/^http/, 'ws'),
          ws: true,
          changeOrigin: true
        }
      },
    },
    // 项目使用的vite插件。 单独提取到build/vite/plugin中管理
    plugins: createVitePlugins(),
    css: {
      preprocessorOptions: {
        scss: {
          additionalData: '@import "./src/styles/variables.scss";',
          javascriptEnabled: true
        }
      }
    },
    resolve: {
      extensions: ['.mjs', '.js', '.ts', '.jsx', '.tsx', '.json', '.scss', '.css'],
      alias: [
        {
          find: 'vue-i18n',
          replacement: 'vue-i18n/dist/vue-i18n.cjs.js'
        },
        {
          find: /\@\//,
          replacement: `${pathResolve('src')}/`
        }
      ]
    },
    optimizeDeps: {
      include,
      exclude: [
        "pdfjs-dist/build/pdf.mjs",
        "pdfjs-dist/legacy/build/pdf.mjs",
        "pdfjs-dist/legacy/build/pdf.worker.mjs",
      ],
    },
    build: {
      minify: 'terser',
      outDir: env.VITE_OUT_DIR || 'dist',
      sourcemap: env.VITE_SOURCEMAP === 'true' ? 'inline' : false,
      // brotliSize: false,
      terserOptions: {
        compress: {
          drop_debugger: env.VITE_DROP_DEBUGGER === 'true',
          drop_console: env.VITE_DROP_CONSOLE === 'true'
        }
      },
      commonjsOptions: {
        exclude: [
          "pdfjs-dist",
          "pdfjs-dist/legacy/build/pdf.mjs",
          "pdfjs-dist/legacy/build/pdf.worker.mjs",
        ],
      },
    }
  }
}
