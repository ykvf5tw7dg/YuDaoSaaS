# Linux 自动发布脚本

脚本路径：`script/shell/deploy-linux.sh`

## 特性
- 支持 Linux 服务器直接运行
- 默认拉取 `dev` 分支，后续可通过参数改成 `main`、`release/*` 等
- 自动同步代码、编译前后端、备份、更新、发布
- 前端使用软链接切换
- 后端支持重启后健康检查

## 常用参数
- `REPO_DIR`：本地仓库路径
- `BRANCH`：拉取分支，默认 `dev`
- `DEPLOY_ROOT`：发布目录
- `DEPLOY_TARGET`：部署目标，支持 `all|frontend|backend`，默认 `all`
- `FRONTEND_MODE`：前端构建模式，默认 `test`
- `BACKEND_PROFILE`：后端启动环境，默认 `test`
- `HEALTH_URL`：健康检查地址

## 使用示例
```bash
chmod +x ./script/shell/deploy-linux.sh
REPO_DIR=/data/repo/ruoyi-vue-pro-dev2 \
DEPLOY_ROOT=/data/deploy/ruoyi-release \
BRANCH=dev \
DEPLOY_TARGET=all \
FRONTEND_MODE=dev \
BACKEND_PROFILE=dev \
HEALTH_URL=http://127.0.0.1:48080/actuator/health/ \
./script/shell/deploy-linux.sh
```

仅部署前端：
```bash
DEPLOY_TARGET=frontend ./script/shell/deploy-linux.sh
```

仅部署后端：
```bash
DEPLOY_TARGET=backend ./script/shell/deploy-linux.sh
```

## 切正式机时怎么改分支
直接改 `BRANCH=main` 或 `BRANCH=release/xxx` 即可，不需要改脚本内容。
