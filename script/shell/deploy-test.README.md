# 测试机自动发布脚本说明

脚本路径：`script/shell/deploy-test.ps1`

## 功能
- 自动 `git pull` 拉取最新代码
- 自动编译前端（默认 `pnpm build:test`）
- 自动编译后端（`mvn clean package -DskipTests`）
- 自动备份当前发布版本
- 自动更新到新版本
- 可选自动重启后端 Java 进程

## 使用前准备
1. 测试机已安装：`git`、`Node.js`、`pnpm`、`JDK`、`Maven`
2. `RepoDir` 指向测试机本地项目目录
3. 确保 PowerShell 可执行脚本：
   ```powershell
   Set-ExecutionPolicy RemoteSigned -Scope CurrentUser
   ```

## 常用命令
### 1) 发布（不重启后端）
```powershell
powershell -ExecutionPolicy Bypass -File .\script\shell\deploy-test.ps1 `
  -RepoDir "D:\项目\其他\localspacecodex\ruoyi-vue-pro-dev2" `
  -Branch "master" `
  -DeployRoot "D:\deploy\ruoyi-release"
```

### 2) 发布并重启后端（测试环境）
```powershell
powershell -ExecutionPolicy Bypass -File .\script\shell\deploy-test.ps1 `
  -RepoDir "D:\项目\其他\localspacecodex\ruoyi-vue-pro-dev2" `
  -Branch "master" `
  -DeployRoot "D:\deploy\ruoyi-release" `
  -BackendProfile "test" `
  -RestartBackend
```

## 可选参数
- `-FrontendMode test|stage|prod`：前端构建模式，默认 `test`
- `-SkipFrontend`：只发后端
- `-SkipBackend`：只发前端
- `-KeepBackups 10`：保留备份数量，默认 10
