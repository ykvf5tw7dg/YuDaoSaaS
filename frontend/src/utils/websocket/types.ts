/**
 * WebSocket 连接状态类型
 */
export type WebSocketStatus = 'DISCONNECTED' | 'CONNECTING' | 'CONNECTED' | 'RECONNECTING'

/**
 * 重连配置接口
 */
export interface ReconnectConfig {
  /** 最大重试次数 */
  maxRetries: number
  /** 初始延迟（毫秒） */
  initialDelay: number
  /** 最大延迟（毫秒） */
  maxDelay: number
  /** 心跳间隔（毫秒） */
  heartbeatInterval: number
  /** 心跳超时（毫秒） */
  heartbeatTimeout: number
}

/**
 * WebSocket 消息处理器
 */
export type MessageHandler = (data: any) => void

/**
 * 状态变更处理器
 */
export type StatusHandler = (status: WebSocketStatus, retryCount?: number) => void

/**
 * 默认重连配置
 */
export const DEFAULT_RECONNECT_CONFIG: ReconnectConfig = {
  maxRetries: 10,
  initialDelay: 1000,
  maxDelay: 30000,
  heartbeatInterval: 30000,
  heartbeatTimeout: 10000
}

/**
 * 心跳消息类型
 */
export const HEARTBEAT = {
  PING: { type: 'ping' },
  PONG: { type: 'pong' }
}