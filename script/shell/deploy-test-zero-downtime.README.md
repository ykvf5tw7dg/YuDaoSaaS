# 零停机增强发布脚本说明

脚本路径：`script/shell/deploy-test-zero-downtime.ps1`

## 特性
- 固定拉取 `dev` 分支
- 前端：构建后通过 Junction 软链接原子切换 `current/frontend`
- 后端：新进程先在新端口启动，健康检查通过后再切换，并下线旧进程
- 保留发布元数据，支持回溯版本

## 默认关键参数
- `Branch`: `dev`
- `NewBackendPort`: `48080`
- `HealthUrl`: `http://127.0.0.1:48080/actuator/health`
- `FrontendMode`: `test`
- `BackendProfile`: `test`

## 使用示例
```powershell
powershell -ExecutionPolicy Bypass -File .\script\shell\deploy-test-zero-downtime.ps1 `
  -RepoDir "D:\项目\其他\localspacecodex\ruoyi-vue-pro-dev2" `
  -DeployRoot "D:\deploy\ruoyi-release" `
  -BackendProfile "test" `
  -NewBackendPort 48080 `
  -HealthUrl "http://127.0.0.1:48080/actuator/health"
```

## 注意
- 你的网关/Nginx/反向代理建议始终指向 `D:\deploy\ruoyi-release\current` 对应内容。
- 如果后端健康检查地址不是 `/actuator/health`，请传入真实探活 URL。
- Windows 创建 Junction 通常不需要开发者模式，但请确保当前用户有目录写权限。
