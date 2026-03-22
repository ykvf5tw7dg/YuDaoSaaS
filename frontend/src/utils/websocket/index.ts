export * from './types'
export * from './WebSocketManager'

/**
 * 检查是否为本地地址
 * @param url URL 字符串
 * @returns 是否为本地地址
 */
function isLocalAddress(url: string): boolean {
  const localPatterns = [
    'localhost',
    '127.0.0.1',
    '0.0.0.0',
    '::1',
    '[::1]'
  ]
  return localPatterns.some(pattern => url.includes(pattern))
}

/**
 * 动态获取 WebSocket URL
 * 支持局域网访问场景：当通过局域网 IP 访问时，自动使用当前访问地址建立 WebSocket 连接
 * 
 * @param path WebSocket 路径，如 '/infra/ws?token=xxx'
 * @returns 完整的 WebSocket URL
 * 
 * @example
 * // 通过 localhost 访问
 * getWebSocketUrl('/infra/ws?token=xxx') 
 * // 返回: ws://localhost:80/infra/ws?token=xxx
 * 
 * @example
 * // 通过局域网 IP 访问
 * getWebSocketUrl('/infra/ws?token=xxx')
 * // 返回: ws://192.168.1.100:80/infra/ws?token=xxx
 * 
 * @example
 * // 生产环境（VITE_BASE_URL 配置了正式域名）
 * getWebSocketUrl('/infra/ws?token=xxx')
 * // 返回: wss://oa.example.com/infra/ws?token=xxx
 */
export function getWebSocketUrl(path: string): string {
  const baseUrl = import.meta.env.VITE_BASE_URL || ''
  
  // 如果环境变量为空或者是本地地址，使用当前页面地址
  // 这样可以支持局域网 IP 访问
  if (!baseUrl || isLocalAddress(baseUrl)) {
    const protocol = window.location.protocol === 'https:' ? 'wss:' : 'ws:'
    const host = window.location.host
    return `${protocol}//${host}${path}`
  }
  
  // 使用环境变量配置（生产环境）
  // 将 http/https 替换为 ws/wss
  return baseUrl.replace(/^https?/, baseUrl.startsWith('https') ? 'wss' : 'ws') + path
}