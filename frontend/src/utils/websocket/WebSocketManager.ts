import {
  WebSocketStatus,
  ReconnectConfig,
  MessageHandler,
  StatusHandler,
  DEFAULT_RECONNECT_CONFIG,
  HEARTBEAT
} from './types'

/**
 * WebSocket 管理器
 * 支持心跳检测、自动重连、指数退避策略
 */
export class WebSocketManager {
  private ws: WebSocket | null = null
  private url: string = ''
  private status: WebSocketStatus = 'DISCONNECTED'
  private retryCount: number = 0
  private userInitiatedClose: boolean = false
  
  // 定时器
  private heartbeatTimer: ReturnType<typeof setInterval> | null = null
  private heartbeatTimeoutTimer: ReturnType<typeof setTimeout> | null = null
  private reconnectTimer: ReturnType<typeof setTimeout> | null = null
  
  // 配置
  private config: ReconnectConfig
  
  // 回调函数
  private messageHandlers: Set<MessageHandler> = new Set()
  private statusHandlers: Set<StatusHandler> = new Set()
  private reconnectSuccessHandler: (() => void) | null = null
  
  constructor(config: Partial<ReconnectConfig> = {}) {
    this.config = { ...DEFAULT_RECONNECT_CONFIG, ...config }
  }
  
  /**
   * 连接 WebSocket
   */
  connect(url: string): void {
    this.url = url
    this.userInitiatedClose = false
    this.doConnect()
  }
  
  /**
   * 执行连接
   */
  private doConnect(): void {
    if (this.ws && (this.ws.readyState === WebSocket.CONNECTING || this.ws.readyState === WebSocket.OPEN)) {
      console.log('[WebSocket] 连接已存在，跳过')
      return
    }
    
    this.updateStatus(this.retryCount > 0 ? 'RECONNECTING' : 'CONNECTING')
    
    try {
      this.ws = new WebSocket(this.url)
      
      this.ws.onopen = () => {
        console.log('[WebSocket] 连接成功')
        this.onConnected()
      }
      
      this.ws.onmessage = (event) => {
        this.handleMessage(event)
      }
      
      this.ws.onerror = (error) => {
        console.error('[WebSocket] 连接错误:', error)
        this.onError()
      }
      
      this.ws.onclose = (event) => {
        console.log('[WebSocket] 连接关闭:', event.code, event.reason)
        this.onClosed()
      }
    } catch (error) {
      console.error('[WebSocket] 创建连接失败:', error)
      this.onError()
    }
  }
  
  /**
   * 连接成功处理
   */
  private onConnected(): void {
    // 判断是否是重连成功（retryCount > 0 表示之前有过重连尝试）
    const wasReconnected = this.retryCount > 0
    
    this.updateStatus('CONNECTED')
    this.retryCount = 0  // 重置重试计数
    this.startHeartbeat()
    
    // 如果是重连成功，触发回调
    if (wasReconnected && this.reconnectSuccessHandler) {
      console.log('[WebSocket] 重连成功，触发回调')
      this.reconnectSuccessHandler()
    }
  }
  
  /**
   * 消息处理
   */
  private handleMessage(event: MessageEvent): void {
    // 处理心跳响应（后端返回纯文本 "pong"）
    if (event.data === 'pong') {
      console.log('[WebSocket] 收到心跳响应 pong')
      this.resetHeartbeatTimeout()
      return
    }
    
    try {
      const data = JSON.parse(event.data)
      
      // 重置心跳超时计时器
      this.resetHeartbeatTimeout()
      
      // 分发消息给所有处理器
      this.messageHandlers.forEach(handler => {
        try {
          handler(data)
        } catch (error) {
          console.error('[WebSocket] 消息处理器错误:', error)
        }
      })
    } catch (error) {
      console.error('[WebSocket] 解析消息失败:', error)
    }
  }
  
  /**
   * 错误处理
   */
  private onError(): void {
    console.log('[WebSocket] onError 触发，当前状态:', this.status, 'readyState:', this.ws?.readyState)
    this.stopHeartbeat()
    // 注意：onerror 通常会紧跟 onclose，所以这里不更新状态，让 onclose 统一处理
    // 但如果 ws 对象存在但 readyState 不是 OPEN/CLOSING，则需要清理
    if (this.ws && this.ws.readyState !== WebSocket.OPEN && this.ws.readyState !== WebSocket.CLOSING) {
      this.ws = null
    }
  }
  
  /**
   * 关闭处理
   */
  private onClosed(): void {
    console.log('[WebSocket] onClosed 触发，当前状态:', this.status)
    this.stopHeartbeat()
    this.ws = null
    
    // 用户主动关闭不触发重连
    if (this.userInitiatedClose) {
      console.log('[WebSocket] 用户主动关闭，不触发重连')
      this.updateStatus('DISCONNECTED')
      return
    }
    
    // 触发自动重连
    this.attemptReconnect()
  }
  
  /**
   * 尝试重连
   */
  private attemptReconnect(): void {
    if (this.retryCount >= this.config.maxRetries) {
      console.log('[WebSocket] 达到最大重试次数，停止重连')
      this.updateStatus('DISCONNECTED')
      return
    }
    
    this.retryCount++
    const delay = this.calculateReconnectDelay()
    
    console.log(`[WebSocket] 将在 ${delay}ms 后进行第 ${this.retryCount} 次重连`)
    this.updateStatus('RECONNECTING')
    
    this.reconnectTimer = setTimeout(() => {
      this.doConnect()
    }, delay)
  }
  
  /**
   * 计算重连延迟（指数退避）
   */
  private calculateReconnectDelay(): number {
    const delay = this.config.initialDelay * Math.pow(2, this.retryCount - 1)
    return Math.min(delay, this.config.maxDelay)
  }
  
  /**
   * 启动心跳检测
   */
  private startHeartbeat(): void {
    this.stopHeartbeat()
    
    this.heartbeatTimer = setInterval(() => {
      this.sendHeartbeat()
    }, this.config.heartbeatInterval)
  }
  
  /**
   * 停止心跳检测
   */
  private stopHeartbeat(): void {
    if (this.heartbeatTimer) {
      clearInterval(this.heartbeatTimer)
      this.heartbeatTimer = null
    }
    if (this.heartbeatTimeoutTimer) {
      clearTimeout(this.heartbeatTimeoutTimer)
      this.heartbeatTimeoutTimer = null
    }
  }
  
  /**
   * 发送心跳
   */
  private sendHeartbeat(): void {
    if (!this.ws || this.ws.readyState !== WebSocket.OPEN) {
      return
    }
    
    try {
      // 后端框架期望纯文本 "ping"，返回纯文本 "pong"
      this.ws.send('ping')
      console.log('[WebSocket] 发送心跳 ping')
      
      // 启动超时计时器
      this.heartbeatTimeoutTimer = setTimeout(() => {
        console.log('[WebSocket] 心跳超时，判定连接断开')
        this.onHeartbeatTimeout()
      }, this.config.heartbeatTimeout)
    } catch (error) {
      console.error('[WebSocket] 发送心跳失败:', error)
    }
  }
  
  /**
   * 重置心跳超时计时器
   */
  private resetHeartbeatTimeout(): void {
    if (this.heartbeatTimeoutTimer) {
      clearTimeout(this.heartbeatTimeoutTimer)
      this.heartbeatTimeoutTimer = null
    }
  }
  
  /**
   * 心跳超时处理
   */
  private onHeartbeatTimeout(): void {
    console.log('[WebSocket] 心跳超时，准备关闭连接并重连')
    // 先更新状态为断开，让 UI 立即反映
    this.updateStatus('DISCONNECTED')
    // 关闭连接，会触发 onClosed 进而触发重连
    if (this.ws) {
      try {
        this.ws.close()
      } catch (e) {
        console.error('[WebSocket] 关闭连接失败:', e)
        this.ws = null
        // 如果关闭失败，直接触发重连
        this.attemptReconnect()
      }
    } else {
      // 如果 ws 已经是 null，直接触发重连
      this.attemptReconnect()
    }
  }
  
  /**
   * 更新状态并通知
   */
  private updateStatus(status: WebSocketStatus): void {
    this.status = status
    this.statusHandlers.forEach(handler => {
      try {
        handler(status, this.retryCount)
      } catch (error) {
        console.error('[WebSocket] 状态处理器错误:', error)
      }
    })
  }
  
  // ==================== 公共方法 ====================
  
  /**
   * 手动重连
   */
  reconnect(): void {
    this.retryCount = 0
    this.userInitiatedClose = false
    
    // 清除重连定时器
    if (this.reconnectTimer) {
      clearTimeout(this.reconnectTimer)
      this.reconnectTimer = null
    }
    
    // 关闭现有连接
    if (this.ws) {
      this.ws.close()
      this.ws = null
    }
    
    this.doConnect()
  }
  
  /**
   * 关闭连接（用户主动）
   */
  close(): void {
    this.userInitiatedClose = true
    
    // 清除重连定时器
    if (this.reconnectTimer) {
      clearTimeout(this.reconnectTimer)
      this.reconnectTimer = null
    }
    
    this.stopHeartbeat()
    
    if (this.ws) {
      this.ws.close()
      this.ws = null
    }
    
    this.updateStatus('DISCONNECTED')
  }
  
  /**
   * 发送消息
   */
  send(data: any): boolean {
    if (!this.ws || this.ws.readyState !== WebSocket.OPEN) {
      console.warn('[WebSocket] 连接未打开，无法发送消息')
      return false
    }
    
    try {
      const message = typeof data === 'string' ? data : JSON.stringify(data)
      this.ws.send(message)
      return true
    } catch (error) {
      console.error('[WebSocket] 发送消息失败:', error)
      return false
    }
  }
  
  /**
   * 添加消息处理器
   */
  onMessage(handler: MessageHandler): () => void {
    this.messageHandlers.add(handler)
    return () => this.messageHandlers.delete(handler)
  }
  
  /**
   * 添加状态处理器
   */
  onStatus(handler: StatusHandler): () => void {
    this.statusHandlers.add(handler)
    return () => this.statusHandlers.delete(handler)
  }
  
  /**
   * 设置重连成功回调
   */
  onReconnectSuccess(handler: () => void): void {
    this.reconnectSuccessHandler = handler
  }
  
  /**
   * 获取当前状态
   */
  getStatus(): WebSocketStatus {
    return this.status
  }
  
  /**
   * 获取重试次数
   */
  getRetryCount(): number {
    return this.retryCount
  }
  
  /**
   * 是否已连接
   */
  isConnected(): boolean {
    return this.ws !== null && this.ws.readyState === WebSocket.OPEN
  }
  
  /**
   * 获取实际连接状态（基于 WebSocket readyState）
   */
  getActualState(): WebSocketStatus {
    if (!this.ws) {
      return 'DISCONNECTED'
    }
    switch (this.ws.readyState) {
      case WebSocket.CONNECTING:
        return this.retryCount > 0 ? 'RECONNECTING' : 'CONNECTING'
      case WebSocket.OPEN:
        return 'CONNECTED'
      case WebSocket.CLOSING:
      case WebSocket.CLOSED:
      default:
        return 'DISCONNECTED'
    }
  }
}

// 创建单例工厂
let instance: WebSocketManager | null = null

/**
 * 获取 WebSocket 管理器实例（单例）
 */
export function getWebSocketManager(config?: Partial<ReconnectConfig>): WebSocketManager {
  if (!instance) {
    instance = new WebSocketManager(config)
  }
  return instance
}

/**
 * 重置 WebSocket 管理器实例
 */
export function resetWebSocketManager(): void {
  if (instance) {
    instance.close()
    instance = null
  }
}